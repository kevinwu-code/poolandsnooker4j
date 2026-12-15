
package lib;

import jgame.JGColor;
import jgame.platform.JGEngine;

public class Pocket {

	private final double x;
	private final double y;
	private final double radius;
	private static final double CAPTURE_RADIUS = 30;

	public Pocket(double x, double y,
			double radius) {

		this.x = x;
		this.y = y;
		this.radius = radius;
		// TODO: Initialize variables
	}

	public boolean contains(Ball ball) {
		// TODO: Detect whether a ball enters the pocke

		double dx = ball.x - this.x;
		double dy = ball.y - this.y;
		return ((dx * dx)
				+ (dy * dy)) <= (CAPTURE_RADIUS
						* CAPTURE_RADIUS);

	}

	public void paint(JGEngine engine) {
		// TODO: Render the pocket

		engine.setColor(new JGColor(0, 0, 0));
		
		engine.drawOval(x, y, radius, radius, true, false);
		
		
	}
	
}