package mutliplayer;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

public final class PoolClient
		implements AutoCloseable {
	private final Socket socket = new Socket();
	private final AtomicBoolean closed = new AtomicBoolean();
	private final Queue<String> incoming;
	private final BlockingQueue<String> outgoing;
	private final Thread writer;

	private PoolClient(Queue<String> incoming,
			BlockingQueue<String> outgoing) {
		this.incoming = incoming;
		this.outgoing = outgoing;
		this.writer = new Thread(this::writeLoop,
				"pool-writer");
	}

	public static PoolClient connectAsync(
			String host, int port,
			Queue<String> incoming,
			BlockingQueue<String> outgoing) {

		PoolClient client = new PoolClient(
				incoming, outgoing);
		new Thread(
				() -> client.readLoop(host, port),
				"pool-reader").start();
		return client;
	}

	private void readLoop(String host, int port) {
		try {
			socket.connect(new InetSocketAddress(
					host, port), 5000);

			try (BufferedReader in = new BufferedReader(
					new InputStreamReader(socket
							.getInputStream(),
							StandardCharsets.UTF_8))) {

				writer.start();

				String message;
				while ((message = in
						.readLine()) != null) {
					incoming.offer(message);
				}
			}
		} catch (IOException e) {
			if (!closed.get()) {
				System.err.println(
						"Connection failed: "
								+ e.getMessage());
			}
		} finally {
			close();
		}
	}

	private void writeLoop() {
		try (BufferedWriter out = new BufferedWriter(
				new OutputStreamWriter(
						socket.getOutputStream(),
						StandardCharsets.UTF_8))) {

			while (!closed.get()) {
				String message = outgoing.take();
				out.write(message);
				out.newLine();
				out.flush();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} catch (IOException e) {
			if (!closed.get()) {
				System.err.println("Send failed: "
						+ e.getMessage());
			}
		} finally {
			close();
		}
	}

	public boolean isClosed() {
		return closed.get();
	}

	@Override
	public void close() {
		if (!closed.compareAndSet(false, true))
			return;

		try {
			socket.close(); // Unblocks the reader if it's waiting.
		} catch (IOException e) {
			System.err.println(
					"Could not close socket: "
							+ e.getMessage());
		} finally {
			writer.interrupt(); // Unblocks outgoing.take().
		}
	}
}