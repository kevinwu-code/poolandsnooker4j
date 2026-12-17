package snooker4j;

import static lib.PoolColors.BLACK;
import static lib.PoolColors.BLUE;
import static lib.PoolColors.GREEN;
import static lib.PoolColors.MAROON;
import static lib.PoolColors.ORANGE;
import static lib.PoolColors.PURPLE;
import static lib.PoolColors.RED;
import static lib.PoolColors.YELLOW;

import java.util.ArrayList;
import java.util.List;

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
import lib.StripeBall;
import lib.hitTimer;

public class PoolGame extends JGEngine {

	public static final int WIDTH = 1500;
	public static final int HEIGHT = 700;

	private final List<Ball> balls = new ArrayList<>();
	private long lastFpsTime = System
			.currentTimeMillis();
	private int frameCount = 0;
	private int currentFps = 0;
	private PoolTable table;
	private CueBall cueBall;
	private CueStick cueStick;
	private Raycast raycast;

	private PowerController powerController;
	private PhysicsEngine pEngine;
	private PowerBar powerBar;
	private PoolPockets poolPockets;
	private hitTimer hitT;
	private Timer timer;
	private double seconds = 40;

	// Testing
	public PoolGame() {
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

		System.out.println("seconds: " + seconds);
		timer = new Timer(10) {
			public void tick() {
				seconds -= 0.01;
				if (seconds == 0) {
					timer.off();
				}
				hitT.updateTimer(seconds);

			}
		};
		timer.on();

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

		hitT = new hitTimer(this);

		pEngine = new PhysicsEngine(balls,
				poolPockets);
	}

	private void initializeBalls() {

		balls.clear();
		balls.add(cueBall);

		// Row 1

		balls.add(new SolidBall(780, 350, 12,
				YELLOW, 1, CollisionsIds.BALL));

		balls.add(new SolidBall(802, 363, 12, RED,
				3, CollisionsIds.BALL));
		balls.add(new StripeBall(802, 337, 12,
				RED, 11, CollisionsIds.BALL));

		balls.add(new StripeBall(824, 376, 12,
				GREEN, 14, CollisionsIds.BALL));
		balls.add(new SolidBall(824, 350, 12,
				BLACK, 8, CollisionsIds.BALL));
		balls.add(new SolidBall(824, 324, 12,
				GREEN, 6, CollisionsIds.BALL));

		balls.add(new StripeBall(846, 389, 12,
				YELLOW, 2, CollisionsIds.BALL));
		balls.add(new SolidBall(846, 363, 12,
				PURPLE, 4, CollisionsIds.BALL));
		balls.add(new StripeBall(846, 337, 12,
				MAROON, 15, CollisionsIds.BALL));
		balls.add(new StripeBall(846, 311, 12,
				ORANGE, 13, CollisionsIds.BALL));

		balls.add(new StripeBall(868, 402, 12,
				PURPLE, 12, CollisionsIds.BALL));
		balls.add(new SolidBall(868, 376, 12,
				ORANGE, 5, CollisionsIds.BALL));
		balls.add(new StripeBall(868, 350, 12,
				BLUE, 10, CollisionsIds.BALL));
		balls.add(new SolidBall(868, 324, 12,
				BLUE, 2, CollisionsIds.BALL));
		balls.add(new SolidBall(868, 298, 12,
				MAROON, 7, CollisionsIds.BALL));
	}

	public boolean isAnyBallMoving() {
		return balls.stream()
				.anyMatch(Ball::isMoving);
	}

	@Override
	public void doFrame() {
		pEngine.update();
		moveObjects();

		checkCollision(CollisionsIds.BALL,
				CollisionsIds.BALL);

		if (!isAnyBallMoving()) {
			powerController.update();

		}

		raycast.update();
	}

	@Override
	public void paintFrame() {
		super.paintFrame(); // Keep default engine drawing

		frameCount++;
		long now = System.currentTimeMillis();
		if (now - lastFpsTime >= 1000) {
			currentFps = frameCount;
			frameCount = 0;
			lastFpsTime = now;
		}

		// Draw the FPS counter in the top-left corner
		drawString("FPS: " + currentFps, 10, 10,
				-1);
		if (table == null || raycast == null)
			return;

		table.paint();

		raycast.paint();

		// Render all balls, including the cue ball
		for (Ball ball : balls) {
			ball.paint();
		}

		powerBar.paint(
				powerController.getPower());

		if (!isAnyBallMoving()) {
			cueStick.paint();
			powerController.paint();
		}

		hitT.paint();

	}

	public static void main(String[] args) {
		new PoolGame();
	}
}