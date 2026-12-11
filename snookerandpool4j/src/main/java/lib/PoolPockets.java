package lib;

import jgame.JGColor;
import jgame.platform.JGEngine;

public class PoolPockets {

	private final JGEngine engine;

	public PoolPockets(JGEngine engine) {
		// TODO Auto-generated constructor stub
		this.engine = engine;
	}

	public void paint() {

		// Draw top corners
		engine.setColor(new JGColor(0, 0, 0));
		engine.drawOval(PoolTable.LEFT - 15,
				PoolTable.TOP - 15, 36, 36, true,
				false);

		engine.setColor(new JGColor(0, 0, 0));
		engine.drawOval(PoolTable.RIGHT - 15,
				PoolTable.TOP - 15, 36, 36, true,
				false);

		// Draw bottom corners
		engine.setColor(new JGColor(0, 0, 0));
		engine.drawOval(PoolTable.LEFT - 15,
				PoolTable.BOTTOM - 15, 36, 36,
				true, false);

		engine.setColor(new JGColor(0, 0, 0));
		engine.drawOval(PoolTable.RIGHT - 15,
				PoolTable.BOTTOM - 15, 36, 36,
				true, false);

		// Draw middle pockets

		engine.setColor(new JGColor(0, 0, 0));
		engine.drawOval(
				(PoolTable.LEFT + PoolTable.RIGHT)
						/ 2,
				PoolTable.TOP - 15, 36, 36, true,
				false);

		engine.setColor(new JGColor(0, 0, 0));
		engine.drawOval(
				(PoolTable.LEFT + PoolTable.RIGHT)
						/ 2,
				PoolTable.BOTTOM - 15, 36, 36,
				true, false);

	}

}
