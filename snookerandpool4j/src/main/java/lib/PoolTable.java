package lib;

import jgame.JGColor;
import jgame.platform.JGEngine;

public class PoolTable {

	public static final int LEFT = 100;
	public static final int RIGHT = 1100;
	public static final int TOP = 100;
	public static final int BOTTOM = 600;

	public PoolPockets poolpockets;

	private final JGEngine engine;

	public PoolTable(JGEngine engine) {
		this.engine = engine;
		this.poolpockets = new PoolPockets(
				engine);
	}

	public void paint() {

		// Wooden frame
		engine.setColor(new JGColor(121, 80, 53));
		engine.drawRect(60, 60, 1080, 580, true,
				false);

		// Cushions
		engine.setColor(new JGColor(22, 78, 54));
		engine.drawRect(80, 80, 1040, 540, true,
				false);

		// Playing surface
		engine.setColor(new JGColor(40, 131, 84));
		engine.drawRect(LEFT, TOP, RIGHT - LEFT,
				BOTTOM - TOP, true, false);
		// Draw pool pockets
		poolpockets.paint();
	}
}
