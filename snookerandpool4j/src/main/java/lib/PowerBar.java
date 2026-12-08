package lib;

import jgame.JGColor;
import jgame.platform.JGEngine;

public class PowerBar {

	private static final int X = 1150;
	private static final int Y = 100;
	private static final int WIDTH = 25;
	private static final int HEIGHT = 500;

	private final JGEngine engine;

	public PowerBar(JGEngine engine) {
		this.engine = engine;
	}

	public void paint(double power) {

		double percentage = Math.max(0,
				Math.min(1, power));
		double fillHeight = HEIGHT * percentage;

		engine.setColor(new JGColor(30, 30, 30));
		engine.drawRect(X, Y, WIDTH, HEIGHT, true,
				false);

		if (percentage >= 0.8) {
			engine.setColor(JGColor.red);
		} else if (percentage >= 0.5) {
			engine.setColor(JGColor.yellow);
		} else {
			engine.setColor(JGColor.green);
		}

		engine.drawRect(X,
				Y + HEIGHT - fillHeight, WIDTH,
				fillHeight, true, false);

		engine.setColor(JGColor.white);
		engine.drawRect(X, Y, WIDTH, HEIGHT,
				false, false);
	}
}
