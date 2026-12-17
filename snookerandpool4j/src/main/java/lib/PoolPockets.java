package lib;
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
	
		 double[] x1 = {78.77, 104.65, 123.38, 97.50};
		 double[] y1 = {104.11, 77.88, 96.61, 122.84};
		 
		 double[] x2 = {123.38, 97.50, 78.77, 104.65};
		 double[] y2 = {604.11, 577.88, 596.61, 622.84};
		 
		 double[] x3 = {1123.38, 1097.50, 1078.77, 1104.65};
		 double[] y3 = {104.11, 77.88, 96.61, 122.84};
		
		 double[] x4 = {1078.77, 1104.65, 1123.38, 1097.50};
		 double[] y4 = {604.11, 577.88, 596.61, 622.84};
		 
		 JGColor[] col = {
				    JGColor.black,
				    JGColor.black,
				    JGColor.black,
				    JGColor.black
				};
		 
		 engine.drawPolygon(x1, y1, col, 4, true, false);
		 engine.drawPolygon(x2, y2, col, 4, true, false);
		 engine.drawPolygon(x3, y3, col, 4, true, false);
		 engine.drawPolygon(x4, y4, col, 4, true, false);

		 
		 
		 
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