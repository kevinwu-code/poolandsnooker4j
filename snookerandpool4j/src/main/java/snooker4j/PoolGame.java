package snooker4j;

import java.util.ArrayList;
import java.util.List;

import jgame.JGColor;
import jgame.platform.JGEngine;
import lib.Ball;
import lib.CueBall;
import lib.PoolTable;
import lib.PowerBar;
import lib.PowerController;
import lib.Raycast;
import lib.SolidBall;
import lib.StripeBall;

public class PoolGame extends JGEngine {

	public static final int WIDTH = 1200;
	public static final int HEIGHT = 700;

	private final List<Ball> balls = new ArrayList<>();

	private PoolTable table;
	private CueBall cueBall;
	private CueStick cueStick;
	private Raycast raycast;

	private PowerController powerController;
	private PowerBar powerBar;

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

		setFrameRate(60, 2);

		table = new PoolTable(this);

		cueBall = new CueBall(350, 350, 12);
		cueStick = new CueStick(cueBall);

		initializeBalls();

		raycast = new Raycast(this, cueBall,
				cueStick, balls);

		powerController = new PowerController(
				this, cueBall, cueStick);

		powerBar = new PowerBar(this);
	}

	private void initializeBalls() {

		balls.clear();

		// Cue ball
		balls.add(cueBall);

		// Row 1
		balls.add(new SolidBall(780, 350, 12,
				JGColor.yellow));

		// Row 2
		balls.add(new SolidBall(802, 363, 12,
				JGColor.red));
		balls.add(new StripeBall(802, 337, 12,
				JGColor.red));

		// Row 3
		balls.add(new StripeBall(824, 376, 12,
				JGColor.green));
		balls.add(new SolidBall(824, 350, 12,
				JGColor.black));
		balls.add(new SolidBall(824, 324, 12,
				JGColor.green));

		// Row 4
		balls.add(new StripeBall(846, 389, 12,
				JGColor.yellow));
		balls.add(new SolidBall(846, 363, 12,
				JGColor.purple));
		balls.add(new StripeBall(846, 337, 12,
				JGColor.maroon));
		balls.add(new StripeBall(846, 311, 12,
				JGColor.orange));

		// Row 5
		balls.add(new StripeBall(868, 402, 12,
				JGColor.purple));
		balls.add(new SolidBall(868, 376, 12,
				JGColor.orange));
		balls.add(new StripeBall(868, 350, 12,
				JGColor.blue));
		balls.add(new SolidBall(868, 324, 12,
				JGColor.blue));
		balls.add(new SolidBall(868, 298, 12,
				JGColor.maroon));
	}

	public boolean isAnyBallMoving() {
		return balls.stream()
				.anyMatch(Ball::isMoving);
	}

	@Override
	public void doFrame() {

		moveObjects();

		if (!isAnyBallMoving()) {
			powerController.update();
		}

		raycast.update();
	}

	@Override
	public void paintFrame() {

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
	}

	public static void main(String[] args) {
		new PoolGame();
	}
}