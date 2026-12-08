package lib;

public final class CollisionHandler {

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
}