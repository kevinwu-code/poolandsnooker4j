package snooker4j;

import jgame.JGColor;
import jgame.JGObject;

public class CueBall extends JGObject {

	private final double radius;
	private static final double MAX_SPEED = 15.0;
	private static final double RESTITUTION = 0.85;

	public CueBall(double x, double y,
			double radius) {
		super("cueball", true, x, y, 1, null);

		this.radius = radius;
	}

	@Override
	public void paint() {
		eng.setColor(JGColor.white);

		eng.drawOval(x, y, radius * 2, radius * 2,
				true, true);
	}

	public void checkWallCollision() {

		// Left wall
		if (x - radius <= PoolGame.LEFT) {
			x = PoolGame.LEFT + radius;
			xspeed = Math.abs(xspeed)
					* RESTITUTION;
		}

		// Right wall
		else if (x + radius >= PoolGame.RIGHT) {
			x = PoolGame.RIGHT - radius;
			xspeed = -Math.abs(xspeed)
					* RESTITUTION;
		}

		// Top wall
		if (y - radius <= PoolGame.TOP) {
			y = PoolGame.TOP + radius;
			yspeed = Math.abs(yspeed)
					* RESTITUTION;
		}

		// Bottom wall
		else if (y + radius >= PoolGame.BOTTOM) {
			y = PoolGame.BOTTOM - radius;
			yspeed = -Math.abs(yspeed)
					* RESTITUTION;
		}
	}

	/*
	 * find "N" unit vector: dx = ball2.x - ball1.x dy = ball2.y-ball1.y find
	 * multiple: MAth.sqrt(dx^dx+dy*dy) n:(dx/multiple,dy/multiple)
	 */

	public void shoot(double power,
			double angle) {

		if (isMoving())
			return;

		double velocity = power * MAX_SPEED;

		xspeed = velocity * Math.cos(angle);
		yspeed = velocity * Math.sin(angle);
		power = Math.max(0, Math.min(1, power));

		double initialVelocity = power
				* MAX_SPEED;

		xspeed = initialVelocity
				* Math.cos(angle);
		yspeed = initialVelocity
				* Math.sin(angle);
	}

	public boolean isMoving() {
		return Math.hypot(xspeed, yspeed) > 0.05;
	}

	@Override
	public void move() {
		checkWallCollision();
		// Movement physics will go here later.
		xspeed *= 0.985;
		yspeed *= 0.985;

		if (Math.hypot(xspeed, yspeed) < 0.05) {
			xspeed = 0;
			yspeed = 0;
		}
	}
}