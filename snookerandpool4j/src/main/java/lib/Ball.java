package lib;

import jgame.JGColor;
import jgame.JGObject;

public abstract class Ball extends JGObject {

	protected final double radius;
	protected final JGColor color;
	protected int number;

	private static final double FRICTION = 0.985;
	private static final double RESTITUTION = 0.90;
	private static final double STOP_THRESHOLD = 0.05;
	

	public Ball(String name, double x, double y,
			double radius, JGColor color,
			 int COLLISION_ID) {
		super(name, true, x, y, COLLISION_ID,
				null);

		this.radius = radius;
		this.color = color;

		setBBox((int) -radius, (int) -radius,
				(int) (radius * 2),
				(int) (radius * 2));
	}

	public Ball(String name, double x, double y,
			double radius, JGColor color,int number,
			 int COLLISION_ID) {

		super(name, true, x, y, COLLISION_ID,
				null);

		this.radius = radius;
		this.color = color;
		this.number = number;

		setBBox((int) -radius, (int) -radius,
				(int) (radius * 2),
				(int) (radius * 2));
	}

	@Override
	public void move() {

		handleWallCollision();
		applyFriction();
	}

	private void applyFriction() {

		xspeed *= FRICTION;
		yspeed *= FRICTION;

		if (getSpeed() < STOP_THRESHOLD) {
			xspeed = 0;
			yspeed = 0;
		}
	}

	private void handleWallCollision() {

		if (x - radius <= PoolTable.LEFT) {
			x = PoolTable.LEFT + radius;
			xspeed = Math.abs(xspeed)
					* RESTITUTION;
		}

		if (x + radius >= PoolTable.RIGHT) {
			x = PoolTable.RIGHT - radius;
			xspeed = -Math.abs(xspeed)
					* RESTITUTION;
		}

		if (y - radius <= PoolTable.TOP) {
			y = PoolTable.TOP + radius;
			yspeed = Math.abs(yspeed)
					* RESTITUTION;
		}

		if (y + radius >= PoolTable.BOTTOM) {
			y = PoolTable.BOTTOM - radius;
			yspeed = -Math.abs(yspeed)
					* RESTITUTION;
		}
	}

	public double getSpeed() {
		return Math.hypot(xspeed, yspeed);
	}

	public boolean isMoving() {
		return getSpeed() > 0;
	}

	public double getRadius() {
		return radius;
	}

	public void setVelocity(double vx,
			double vy) {
		xspeed = vx;
		yspeed = vy;
	}

	@Override
	public abstract void paint();
}