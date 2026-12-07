package snooker4j;

import java.util.ArrayList;

import jgame.JGColor;
import jgame.platform.JGEngine;

public class PoolGame extends JGEngine {

	public static final int WIDTH = 1200;
	public boolean isCueBallInPlay = false;
	public static final int HEIGHT = 700;
	public static final int LEFT = 100;
	public static final int RIGHT = 1100;
	public static final int TOP = 100;
	public static final int BOTTOM = 600;
	private double power = 0;
	private final double MAX_POWER = 100;
	private CueBall cueBall;
	ArrayList<Ball> ball = new ArrayList<>();

	private final int POWER_X = 1150;
	private final int POWER_Y = 100;
	private final int POWER_WIDTH = 25;
	private final int POWER_HEIGHT = 500;
	private boolean isDoneDrawing = false;

	private double pullback = 0;
	private double dragStartY = 0;

	private boolean dragging = false;

	private final double MAX_PULLBACK = 150;

	private final int CUE_X = 1160;
	private final int CUE_Y = 150;
	private final int CUE_LENGTH = 280;
	private final int CUE_WIDTH = 12;
	private CueStick cueStick;

	public void drawPowerCue() {

		double y = CUE_Y + pullback;

		// Wooden shaft
		setColor(new JGColor(215, 173, 119));
		drawRect(CUE_X - 4, y, 8, CUE_LENGTH, true, false);

		// Dark handle
		setColor(new JGColor(65, 40, 25));
		drawRect(CUE_X - 7, y + 180, 14, 100, true, false);

		// Blue cue tip
		setColor(JGColor.blue);
		drawRect(CUE_X - 4, y - 5, 8, 5, true, false);
		drawRect(CUE_X - 4, y - 5, 8, 5, true, false);

	}

	public void drawRaycast() {
		if (cueBall.isMoving())
			return;
		double x = cueBall.x;
		double y = cueBall.y;

		double dx = cueStick.getDirectionX();
		double dy = cueStick.getDirectionY();

		double tx = Double.POSITIVE_INFINITY;
		double ty = Double.POSITIVE_INFINITY;

		if (dx > 0)
			tx = (RIGHT - x) / dx;
		else if (dx < 0)
			tx = (LEFT - x) / dx;

		if (dy > 0)
			ty = (BOTTOM - y) / dy;
		else if (dy < 0)
			ty = (TOP - y) / dy;

		double t = Math.min(tx, ty);

		setColor(JGColor.white);

		for (double i = 15; i < t; i += 12) {
			drawOval(x + dx * i, y + dy * i, 3, 3, true, true);
		}
	}

	public void updatePowerCue() {

		double mouseX = getMouseX();
		double mouseY = getMouseY();

		boolean pressed = getMouseButton(1);

		if (pressed) {

			// Check if the player clicked the cue
			if (!dragging) {

				boolean insideCue = Math.abs(mouseX - CUE_X) <= 15
						&& mouseY >= CUE_Y - 5 && mouseY <= CUE_Y + CUE_LENGTH;

				if (insideCue) {
					dragging = true;
					dragStartY = mouseY;
				}
			}

			// Follow the mouse vertically
			if (dragging) {
				pullback = Math.max(0,
						Math.min(MAX_PULLBACK, mouseY - dragStartY));
				pullback = Math.max(0,
						Math.min(MAX_PULLBACK, mouseY - dragStartY));
				System.out.println(pullback);
			}

		} else if (dragging) {

			double power = pullback / MAX_PULLBACK;

			System.out.println("Shot power: " + power);
			power = pullback / MAX_PULLBACK;
			cueBall.shoot(power, cueStick.getAngle());
			System.out.println("Shot power: " + power);

			// Shoot the ball here later

			dragging = false;
			pullback = 0;
		}
	}

	public void drawPowerBar() {

		double percentage = power / MAX_POWER;
		double fillHeight = POWER_HEIGHT * percentage;

		// Background
		setColor(new JGColor(30, 30, 30));
		drawRect(POWER_X, POWER_Y, POWER_WIDTH, POWER_HEIGHT, true, false);

		// Dynamic fill colour
		if (percentage >= 0.8) {
			setColor(JGColor.red);
		} else if (percentage >= 0.5) {
			setColor(JGColor.yellow);
		} else {
			setColor(JGColor.green);
		}

		// Power indicator
		drawRect(POWER_X, POWER_Y + POWER_HEIGHT - fillHeight, POWER_WIDTH,
				fillHeight, true, false);

		// White outline
		setColor(JGColor.white);
		drawRect(POWER_X, POWER_Y, POWER_WIDTH, POWER_HEIGHT, false, false);
	}

	public void drawTable() {
		setColor(new JGColor(121, 80, 53));
		drawRect(60, 60, 1080, 580, true, false);

		// Cushions
		setColor(new JGColor(22, 78, 54));
		drawRect(80, 80, 1040, 540, true, false);

		// Playing surface
		setColor(new JGColor(40, 131, 84));
		drawRect(100, 100, 1000, 500, true, false);
	}

	public PoolGame() {
		initEngine(WIDTH, HEIGHT);
	}

	@Override
	public void initCanvas() {
		setCanvasSettings(1, 1, WIDTH, HEIGHT, JGColor.white,
				new JGColor(34, 39, 46), null);
	}

	@Override
	public void initGame() {
		setFrameRate(60, 2);

		cueBall = new CueBall(350, 350, 12);

		ball = new ArrayList<>();
		ball.add(new Ball(600, 350, 12, JGColor.black));
		cueStick = new CueStick(cueBall);
	}

	@Override
	public void doFrame() {
		// TODO Auto-generated method stub
		super.doFrame();

		moveObjects();
		updatePowerCue();
	}

	@Override
	public void paintFrame() {

		// Wooden frame
		drawTable();
		drawRaycast();

		drawPowerBar();
		isDoneDrawing = true;

		if (isDoneDrawing) {
			if (cueBall != null) {
				cueBall.paint();
			}

			for (Ball _ball : ball) {
				_ball.paint();
			}
			if (cueStick != null) {
				cueStick.paint();
			}
			drawPowerCue();
		}
	}

	public static void main(String[] args) {
		new PoolGame();
	}
}