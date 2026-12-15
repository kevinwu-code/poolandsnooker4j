package test;

import static lib.PoolColors.YELLOW;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

import jgame.JGColor;
import jgame.platform.JGEngine;
import lib.Ball;
import lib.CueBall;
import lib.PhysicsEngine;
import lib.PoolPockets;
import lib.PoolTable;
import lib.PowerBar;
import lib.PowerController;
import lib.Raycast;
import lib.SolidBall;
import mutliplayer.PoolClient;
import mutliplayer.PoolServer;
import mutliplayer.ShotPlayback;
import mutliplayer.TableSnapshot;
import mutliplayer.TableSnapshot.BallState;
import mutliplayer.TableSnapshot.Player;
import snooker4j.CollisionsIds;
import snooker4j.CueStick;

public class Host extends JGEngine {

	public static final int WIDTH = 1200;
	public static final int HEIGHT = 700;
	private static final long SNAPSHOT_INTERVAL_MS = 50;

	private final List<Ball> balls = new ArrayList<>();
	private final Set<Ball> playbackHiddenBalls = new HashSet<>();
	// The physics list shrinks on a pocket; this list keeps the original IDs.
	private final List<Ball> ballsById = new ArrayList<>();
	private final Queue<String> incoming = new ConcurrentLinkedQueue<>();
	private final BlockingQueue<String> outgoing = new LinkedBlockingQueue<>();
	private final String serverAddress;
	private Player player;
	private Player turn;
	private long lastShotId;
	private long shotStartedAt;
	private long lastSnapshotMs;
	private boolean localShotActive;
	private ShotPlayback playback;
	private PoolTable table;
	private CueBall cueBall;
	private CueStick cueStick;
	private Raycast raycast;

	private PowerController powerController;
	private PhysicsEngine pEngine;
	private PoolClient client;
	private PowerBar powerBar;
	private PoolPockets poolPockets;

	public Host() {
		this("localhost");
	}

	public Host(String serverAddress) {
		this.serverAddress = serverAddress;
		initEngine(WIDTH, HEIGHT);
	}

	@Override
	public void initCanvas() {

		setCanvasSettings(1, 1, WIDTH, HEIGHT,
				JGColor.white,
				new JGColor(34, 39, 46), null);
	}

	@Override
	public void initGame() {

		setFrameRate(60, 2);
		poolPockets = new PoolPockets(this);

		table = new PoolTable(this);

		cueBall = new CueBall(350, 350, 12);
		cueStick = new CueStick(cueBall);

		initializeBalls();

		raycast = new Raycast(this, cueBall,
				cueStick, balls);

		powerController = new PowerController(
				this, cueBall, cueStick);

		powerBar = new PowerBar(this);

		pEngine = new PhysicsEngine(balls,
				poolPockets);
		client = PoolClient.connectAsync(serverAddress,
				PoolServer.PORT, incoming, outgoing);
	}

	private void initializeBalls() {

		balls.clear();
		balls.add(cueBall);
		balls.add(new SolidBall(780, 350, 12,
				YELLOW, 1, CollisionsIds.BALL));

		ballsById.clear();
		ballsById.addAll(balls);
	}

	public boolean isAnyBallMoving() {
		return balls.stream()
				.anyMatch(Ball::isMoving);
	}

	@Override
	public void doFrame() {
		for (int i = 0; i < 32; i++) {
			String message = incoming.poll();
			if (message == null) break;
			applyServerMessage(message);
		}

		if (playback != null) {
			updatePlayback();
			return;
		}
		if (!isLocalTurn()) return;

		if (localShotActive) {
			pEngine.update();
			moveObjects();
			checkCollision(CollisionsIds.BALL, CollisionsIds.BALL);
			long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - shotStartedAt);
			if (!isAnyBallMoving()) {
				Player nextTurn = player.other();
				outgoing.offer(encodeTableSnapshot(elapsedMs, nextTurn));
				lastShotId++;
				localShotActive = false;
				setTurn(nextTurn);
			} else if (elapsedMs - lastSnapshotMs >= SNAPSHOT_INTERVAL_MS) {
				outgoing.offer(encodeTableSnapshot(elapsedMs, null));
				lastSnapshotMs = elapsedMs;
			}
			return;
		}

		cueStick.move();
		raycast.update();
		powerController.update();
		if (isAnyBallMoving()) {
			shotStartedAt = System.nanoTime();
			lastSnapshotMs = 0;
			localShotActive = true;
			outgoing.offer(encodeTableSnapshot(0, null));
		}
	}

	private boolean isLocalTurn() {
		return client != null && !client.isClosed() && player != null && turn == player;
	}

	private void setTurn(Player nextTurn) {
		turn = nextTurn;
		System.out.println("Turn: " + turn + " (you are " + player + ")");
	}

	/*
	 * Live: STATE <shotId> <elapsedMs> <id,x,y,pocketed> ...
	 * Final: END <shotId> <elapsedMs> <nextTurn> <id,x,y,pocketed> ...
	 * PoolClient adds the newline. IDs come from the original rack, not the live list.
	 */
	private String encodeTableSnapshot(long elapsedMs, Player nextTurn) {
		List<BallState> states = new ArrayList<>(ballsById.size());
		for (int id = 0; id < ballsById.size(); id++) {
			Ball ball = ballsById.get(id);
			boolean pocketed = !balls.contains(ball);
			states.add(new BallState(id, pocketed ? 0 : ball.x,
					pocketed ? 0 : ball.y, pocketed));
		}
		long shotId = lastShotId + 1;
		return nextTurn == null ? TableSnapshot.duringShot(shotId, elapsedMs, states).encode()
				: new TableSnapshot(shotId, elapsedMs, nextTurn, states).encode();
	}

	private void applyServerMessage(String message) {
		try {
			if (player == null && message.startsWith("YOU ")) {
				player = Player.valueOf(message.substring(4));
			} else if (player != null && turn == null && "READY HOST".equals(message)) {
				setTurn(Player.HOST);
			} else if (message.startsWith("STATE ") || message.startsWith("END ")) {
				receiveSnapshot(TableSnapshot.decode(message, ballsById.size()));
			}
		} catch (IllegalArgumentException e) {
			System.err.println("Ignored multiplayer message: " + e.getMessage());
		}
	}

	private void receiveSnapshot(TableSnapshot snapshot) {
		if (turn == null || player == null || turn == player
				|| snapshot.shotId != lastShotId + 1
				|| (snapshot.isFinal() && snapshot.nextTurn != player)) {
			throw new IllegalArgumentException("Unexpected shot or turn");
		}
		for (BallState state : snapshot.balls) {
			if (!state.pocketed && !balls.contains(ballsById.get(state.id))) {
				throw new IllegalArgumentException("Pocketed ball cannot reappear");
			}
		}
		if (playback != null) {
			playback.add(snapshot);
		} else if (snapshot.isFinal()) {
			applyFinalSnapshot(snapshot); // Also supports clients that only send END.
		} else {
			playback = new ShotPlayback(snapshot, System.nanoTime());
		}
	}

	private void updatePlayback() {
		playback.advance(System.nanoTime());
		TableSnapshot from = playback.current();
		if (from.isFinal()) {
			applyFinalSnapshot(from);
			playback = null;
			return;
		}

		TableSnapshot to = playback.following();
		playbackHiddenBalls.clear();
		for (BallState start : from.balls) {
			Ball ball = ballsById.get(start.id);
			if (start.pocketed) {
				playbackHiddenBalls.add(ball);
				continue;
			}
			BallState end = to.balls.get(start.id);
			// Hold the last visible position until the pocketed frame is reached.
			double blend = end.pocketed ? 0 : playback.blend();
			ball.x = start.x + blend * (end.x - start.x);
			ball.y = start.y + blend * (end.y - start.y);
		}
	}

	private void applyFinalSnapshot(TableSnapshot snapshot) {
		playbackHiddenBalls.clear();
		for (BallState state : snapshot.balls) {
			Ball ball = ballsById.get(state.id);
			if (state.pocketed) {
				if (balls.remove(ball)) ball.remove();
			} else {
				ball.x = state.x;
				ball.y = state.y;
				ball.setVelocity(0, 0);
			}
		}
		lastShotId = snapshot.shotId;
		setTurn(snapshot.nextTurn);
	}

	@Override
	public void paintFrame() {

		if (table == null || raycast == null)
			return;

		table.paint();

		// Render all balls, including the cue ball
		for (Ball ball : balls) {
			if (!playbackHiddenBalls.contains(ball)) ball.paint();
		}

		powerBar.paint(
				powerController.getPower());

		if (isLocalTurn() && !localShotActive) {
			raycast.paint();
			cueStick.paint();
			powerController.paint();
		}
	}

	@Override
	public void destroy() {
		if (client != null) client.close();
		super.destroy();
	}

	public static void main(String[] args) {
		new Host(args.length == 0 ? "localhost" : args[0]);
	}
}