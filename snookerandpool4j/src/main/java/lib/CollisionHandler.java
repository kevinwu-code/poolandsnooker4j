package lib;

public final class CollisionHandler {

	private static final double WALL_RESTITUTION = 0.90;

	private CollisionHandler() {
	}

	public static boolean intersects(double x,
			double y, double radius,
			Ball target) {

		double dx = target.x - x;
		double dy = target.y - y;

		double r = radius + target.getRadius();

		return dx * dx + dy * dy <= r * r;
	}

	public static boolean intersects(Ball a,
			Ball b) {

		if (a == b)
			return false;

		return intersects(a.x, a.y, a.getRadius(),
				b);
	}

	public static boolean intersectsWall(double x,
			double y, double radius) {

		return x - radius < PoolTable.LEFT
				|| x + radius > PoolTable.RIGHT
				|| y - radius < PoolTable.TOP
				|| y + radius > PoolTable.BOTTOM;
	}

	public static void resolveWall(Ball ball) {
		double radius = ball.getRadius();

		// Left & Right walls
		if (ball.x - radius < PoolTable.LEFT) {
			ball.x = PoolTable.LEFT + radius;

			if (ball.xspeed < 0) {
				ball.xspeed *= -WALL_RESTITUTION;
			}
		}

		if (ball.x + radius > PoolTable.RIGHT) {
			ball.x = PoolTable.RIGHT - radius;

			if (ball.xspeed < 0) {
				ball.xspeed *= -WALL_RESTITUTION;
			}
		}

		// Top and bottom wall

		int middle = (PoolTable.LEFT
				+ PoolTable.RIGHT) / 2 - 18;

		if (ball.x - radius < middle - 50
				|| ball.x - radius > middle
						+ 50) {

			if (ball.y - radius < PoolTable.TOP) {

				ball.y = PoolTable.TOP + radius;

				if (ball.yspeed < 0)
					ball.yspeed *= -WALL_RESTITUTION;
			}

		}

		if (ball.y + radius > PoolTable.BOTTOM) {

			ball.y = PoolTable.BOTTOM - radius;

			if (ball.yspeed > 0)
				ball.yspeed *= -WALL_RESTITUTION;
		}
	}

	private static final double BALL_RESTITUTION = 0.90;

	public static void resolve(Ball a, Ball b) {

		if (a == b)
			return;

		// 1. Relative displacement
		double dx = a.x - b.x;
		double dy = a.y - b.y;

		double distance = Math.hypot(dx, dy);
		double minDistance = a.getRadius()
				+ b.getRadius();

		if (distance > minDistance)
			return;

		// 2. Unit normal vector
		double nx = distance == 0 ? 1
				: dx / distance;
		double ny = distance == 0 ? 0
				: dy / distance;

		// 3. Correct positional overlap
		double overlap = minDistance - distance;
		double correction = overlap / 2.0;

		a.x += correction * nx;
		a.y += correction * ny;

		b.x -= correction * nx;
		b.y -= correction * ny;

		// 4. Relative velocity
		double dvx = a.xspeed - b.xspeed;
		double dvy = a.yspeed - b.yspeed;

		double dot = dvx * nx + dvy * ny;

		// Ignore balls moving apart
		if (dot >= 0)
			return;

		// 5. Calculate impulse per unit mass
		double impulse = -(1 + BALL_RESTITUTION)
				/ 2 * dot;

		// Apply momentum transfer
		a.xspeed += impulse * nx;
		a.yspeed += impulse * ny;

		b.xspeed -= impulse * nx;
		b.yspeed -= impulse * ny;
	}
}