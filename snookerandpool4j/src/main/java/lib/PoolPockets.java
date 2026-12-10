package lib;

import java.util.ArrayList;
import java.util.List;

import jgame.platform.JGEngine;

public class PoolPockets {

	private final JGEngine engine;
	private final List<Pocket> pockets = new ArrayList<>();

	private static final double RADIUS = 18;

	public PoolPockets(JGEngine engine) {

		this.engine = engine;

		initializePockets();
	}

	private void initializePockets() {

		double left = PoolTable.LEFT - 15
				+ RADIUS;
		double right = PoolTable.RIGHT - 15
				+ RADIUS;

		double top = PoolTable.TOP - 15 + RADIUS;
		double bottom = PoolTable.BOTTOM - 15
				+ RADIUS;

		double middle = (PoolTable.LEFT
				+ PoolTable.RIGHT) / 2.0 + RADIUS;

		// Top corners
		pockets.add(
				new Pocket(left, top, RADIUS));
		pockets.add(
				new Pocket(right, top, RADIUS));

		// Bottom corners
		pockets.add(
				new Pocket(left, bottom, RADIUS));
		pockets.add(new Pocket(right, bottom,
				RADIUS));

		// Middle pockets
		pockets.add(
				new Pocket(middle, top, RADIUS));
		pockets.add(new Pocket(middle, bottom,
				RADIUS));
	}

	public void paint() {

		for (Pocket pocket : pockets) {
			pocket.paint(engine);
		}
	}

	public Pocket checkCollision(Ball ball) {

		for (Pocket pocket : pockets) {

			if (pocket.contains(ball)) {
				return pocket;
			}
		}

		return null;
	}

	public List<Pocket> getPockets() {
		return pockets;
	}
}