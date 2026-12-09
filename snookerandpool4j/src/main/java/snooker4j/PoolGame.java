package snooker4j;

import java.util.ArrayList;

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

	private PoolTable table;
	private CueBall cueBall;
	private CueStick cueStick;

	private PowerController powerController;
	private PowerBar powerBar;
	private ArrayList<Ball> ball = new ArrayList<>();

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
		
		ball = new ArrayList<>();
		
		
		ball.add(new SolidBall (780,350,12,JGColor.yellow,1));
		
		ball.add(new SolidBall (802,363,12,JGColor.red,3));
		ball.add(new StripeBall(802,337,12,JGColor.red,11));
		
		ball.add(new StripeBall (824,376,12,JGColor.green,14));
		ball.add(new SolidBall (824,350,12,JGColor.black,8));
		ball.add(new SolidBall (824,324,12,JGColor.green,6));
		
		
		ball.add(new StripeBall (846,389,12,JGColor.yellow,2));
		ball.add(new SolidBall (846,363,12,JGColor.purple,4));
		ball.add(new StripeBall (846,337,12,JGColor.maroon,15));
		ball.add(new StripeBall (846,311,12,JGColor.orange,13));
		
		ball.add(new StripeBall (868,402,12,JGColor.purple,12));
		ball.add(new SolidBall (868,376,12,JGColor.orange,5));
		ball.add(new StripeBall (868,350,12,JGColor.blue,10));
		ball.add(new SolidBall (868,324,12,JGColor.blue,2));
		ball.add(new SolidBall (868,298,12,JGColor.maroon,7));
		
		
		
		
		
	}

	@Override
	public void doFrame() {

		moveObjects();

		powerController.update();
	}

	@Override
	public void paintFrame() {

		if (table == null)
			return;

		table.paint();

		Raycast.paint(this, cueBall, cueStick);

		powerBar.paint(
				powerController.getPower());

		cueBall.paint();

		if (!cueBall.isMoving()) {
			cueStick.paint();
			powerController.paint();
		}
		
		for(Ball ball : ball) {
			ball.paint();
		}
		
	}

	public static void main(String[] args) {
		new PoolGame();
	}
}
