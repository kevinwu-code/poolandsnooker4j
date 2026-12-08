package snooker4j;

import jgame.JGColor;
import jgame.platform.JGEngine;
import lib.CueBall;
import lib.PoolTable;
import lib.PowerBar;
import lib.PowerController;
import lib.Raycast;
import lib.TestBall;

public class PoolGame extends JGEngine {

	public static final int WIDTH = 1200;
	public static final int HEIGHT = 700;

	private PoolTable table;
	private CueBall cueBall;
	private CueStick cueStick;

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

		powerController = new PowerController(
				this, cueBall, cueStick);

		powerBar = new PowerBar(this);
	}

	@Override
	public void doFrame() {

		moveObjects();

		powerController.update();
	}

	@Override
	public void paintFrame() {

		TestBall testBall = new TestBall(200, 200,
				12, JGColor.black, 1);

		if (table == null)
			return;

		table.paint();

		Raycast.paint(this, cueBall, cueStick);

		testBall.paint();

		powerBar.paint(
				powerController.getPower());

		cueBall.paint();

		if (!cueBall.isMoving()) {
			cueStick.paint();
			powerController.paint();
		}
	}

	public static void main(String[] args) {
		new PoolGame();
	}
}
