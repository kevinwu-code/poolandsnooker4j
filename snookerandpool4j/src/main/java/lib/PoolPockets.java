package lib;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.List;

import jgame.JGColor;
import jgame.platform.JGEngine;

public class PoolPockets {

	private final JGEngine engine;
	private final List<Pocket> pockets = new ArrayList<>();

	private static final double RADIUS = 36;
	
	private double left;
	private double right;
	private double top;
	private double bottom;
	private double middle;

	public PoolPockets(JGEngine engine) {

		this.engine = engine;

		initializePockets();
	}

	private void initializePockets() {

		left = PoolTable.LEFT - 26;
	    right = PoolTable.RIGHT - 10;

		top = PoolTable.TOP - 26;
		bottom = PoolTable.BOTTOM - 10;

		middle = (PoolTable.LEFT
				+ PoolTable.RIGHT) / 2.0  - 18;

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
				new Pocket(middle, top - 9, RADIUS));
		pockets.add(new Pocket(middle, bottom + 9,
				RADIUS));
		
	}

	public void paint() {
		 engine.setColor(JGColor.black);
		 engine.drawRect(middle + 1, bottom + 10, 36, 20, true, false);
		 engine.drawRect(middle + 1, top + 8, 36, 20, true, false);
		 
		 Graphics2D g2 = (Graphics2D) g;

		 AffineTransform old = g2.getTransform();

		 g2.rotate(Math.toRadians(45), centerX, centerY);

		 engine.drawRect(x, y, width, height, true, false);

		 g2.setTransform(old);
		 
		 
		 
		 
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