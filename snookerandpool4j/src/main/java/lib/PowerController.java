package lib;

import jgame.JGColor;
import jgame.platform.JGEngine;
import snooker4j.CueStick;

public class PowerController {

	private static final double MAX_PULLBACK = 150;

	private static final int CUE_X = 1160;
	private static final int CUE_Y = 150;
	private static final int CUE_LENGTH = 280;

	private final JGEngine engine;
	private final CueBall cueBall;
	private final CueStick cueStick;

	private double pullback = 0;
	private double dragStartY = 0;

	private boolean dragging = false;
	private boolean previouslyPressed = false;

	public PowerController(JGEngine engine,
			CueBall cueBall, CueStick cueStick) {

		this.engine = engine;
		this.cueBall = cueBall;
		this.cueStick = cueStick;
	}

	public double getPower() {
		return pullback / MAX_PULLBACK;
	}

	public boolean isDragging() {
		return dragging;
	}

	public void update() {

		boolean pressed = engine
				.getMouseButton(1);
		boolean justPressed = pressed
				&& !previouslyPressed;
		previouslyPressed = pressed;

		if (cueBall.isMoving()) {
			dragging = false;
			pullback = 0;
			return;
		}

		double mouseX = engine.getMouseX();
		double mouseY = engine.getMouseY();

		if (justPressed
				&& isInsideCue(mouseX, mouseY)) {
			dragging = true;
			dragStartY = mouseY;
		}

		if (pressed && dragging) {

			pullback = Math.max(0,
					Math.min(MAX_PULLBACK,
							mouseY - dragStartY));

		} else if (!pressed && dragging) {

			if (getPower() > 0) {
				cueBall.shoot(getPower(),
						cueStick.getAngle());
			}

			dragging = false;
			pullback = 0;
		}
	}

	private boolean isInsideCue(double x,
			double y) {

		return Math.abs(x - CUE_X) <= 15
				&& y >= CUE_Y - 5
				&& y <= CUE_Y + CUE_LENGTH;
	}

	public void paint() {

		if (cueBall.isMoving())
			return;

		double y = CUE_Y + pullback;

		// Wooden shaft
		engine.setColor(
				new JGColor(215, 173, 119));
		engine.drawRect(CUE_X - 4, y, 8,
				CUE_LENGTH, true, false);

		// Handle
		engine.setColor(new JGColor(65, 40, 25));
		engine.drawRect(CUE_X - 7, y + 180, 14,
				100, true, false);

		// Cue tip
		engine.setColor(JGColor.blue);
		engine.drawRect(CUE_X - 4, y - 5, 8, 5,
				true, false);
	}
}
