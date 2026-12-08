package lib;

import jgame.JGColor;
import jgame.platform.JGEngine;
import snooker4j.CueStick;

public final class Raycast {

	private Raycast() {
	}

	public static double distanceToWall(double x,
			double y, double dx, double dy) {

		double tx = Double.POSITIVE_INFINITY;
		double ty = Double.POSITIVE_INFINITY;

		if (dx > 0)
			tx = (PoolTable.RIGHT - x) / dx;
		else if (dx < 0)
			tx = (PoolTable.LEFT - x) / dx;

		if (dy > 0)
			ty = (PoolTable.BOTTOM - y) / dy;
		else if (dy < 0)
			ty = (PoolTable.TOP - y) / dy;

		return Math.min(tx, ty);
	}

	public static void paint(JGEngine engine,
			CueBall ball, CueStick stick) {

		if (ball.isMoving())
			return;

		double x = ball.x;
		double y = ball.y;

		double dx = stick.getDirectionX();
		double dy = stick.getDirectionY();

		double t = distanceToWall(x, y, dx, dy);

		if (!Double.isFinite(t))
			return;

		engine.setColor(JGColor.white);

		for (double i = 15; i < t; i += 12) {

			engine.drawOval(x + dx * i,
					y + dy * i, 3, 3, true, true);
		}
	}
}
