package snooker4j;

import jgame.JGColor;
import jgame.JGObject;
import lib.CueBall;

public class CueStick extends JGObject {

	private final CueBall ball;

	private final double length = 180;
	private final double gap = 20;
	private final double width = 8;

	private double angle = 0;
	private double previousMouseAngle = 0;

	private boolean dragging = false;
	private boolean previousPressed = false;

	public CueStick(CueBall ball) {
		super("cueStick", true, ball.x, ball.y, 0,
				null);

		this.ball = ball;
	}

	@Override
	public void move() {
		if (ball.isMoving()) {
			dragging = false;
			previousPressed = eng
					.getMouseButton(1);
			return;
		}

		x = ball.x;
		y = ball.y;

		boolean pressed = eng.getMouseButton(1);

		double mouseAngle = Math.atan2(
				eng.getMouseY() - y,
				eng.getMouseX() - x);

		// Initial click
		if (pressed && !previousPressed) {
			dragging = isMouseOverStick();
			previousMouseAngle = mouseAngle;
		}

		// Rotate while dragging
		if (pressed && dragging) {
			angle += mouseAngle
					- previousMouseAngle;
			previousMouseAngle = mouseAngle;
		}

		// Release
		if (!pressed) {
			dragging = false;
		}

		previousPressed = pressed;
	}

	@Override
	public void paint() {

		if (ball.isMoving())
			return;
		double dx = Math.cos(angle);
		double dy = Math.sin(angle);

		eng.setColor(new JGColor(215, 173, 119));

		// Draw the shaft using overlapping circles
		for (double i = gap; i <= gap
				+ length; i++) {

			eng.drawOval(x - dx * i, y - dy * i,
					width, width, true, true);
		}
	}

	public boolean isMouseOverStick() {

		double dx = -Math.cos(angle);
		double dy = -Math.sin(angle);

		double mx = eng.getMouseX() - x;
		double my = eng.getMouseY() - y;

		double projection = mx * dx + my * dy;

		double distance = Math
				.abs(mx * dy - my * dx);

		return projection >= gap
				&& projection <= gap + length
				&& distance <= width / 2 + 8;
	}

	public double getAngle() {
		return angle;
	}

	public double getDirectionX() {
		return Math.cos(angle);
	}

	public double getDirectionY() {
		return Math.sin(angle);
	}

	public boolean isDragging() {
		return dragging;
	}
}