package mutliplayer;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class PoolServer {
	public static final int PORT = 5212;

	public static void main(String[] args)
			throws IOException {
		try (ServerSocket server = new ServerSocket(
				PORT)) {
			System.out.println(
					"Listening on port " + PORT);

			try (Socket host = server.accept();
					Socket guest = server
							.accept()) {

				BufferedWriter toHost = writer(
						host);
				BufferedWriter toGuest = writer(
						guest);

				send(toHost, "YOU HOST");
				send(toGuest, "YOU GUEST");
				send(toHost, "READY HOST");
				send(toGuest, "READY HOST");

				new Thread(
						() -> relay(host, guest,
								toGuest),
						"host-to-guest").start();
				relay(guest, host, toHost);
			}
		}
	}

	private static BufferedWriter writer(
			Socket socket) throws IOException {
		return new BufferedWriter(
				new OutputStreamWriter(
						socket.getOutputStream(),
						StandardCharsets.UTF_8));
	}

	private static void send(BufferedWriter out,
			String message) throws IOException {
		out.write(message);
		out.newLine();
		out.flush();
	}

	private static void relay(Socket from,
			Socket to, BufferedWriter out) {
		// End the match for both players if either disconnects.
		try (Socket source = from;
				Socket destination = to;
				BufferedReader in = new BufferedReader(
						new InputStreamReader(
								source.getInputStream(),
								StandardCharsets.UTF_8))) {

			String message;
			while ((message = in
					.readLine()) != null) {
				send(out, message);
			}
		} catch (IOException e) {
			System.err.println("Relay ended: "
					+ e.getMessage());
		}
	}
}