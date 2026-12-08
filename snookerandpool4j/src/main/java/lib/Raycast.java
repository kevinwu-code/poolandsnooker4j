package lib;

import java.util.List;

import jgame.JGColor;
import jgame.platform.JGEngine;
import snooker4j.CueStick;

public class Raycast {

	private final JGEngine engine;
	private final CueBall cueBall;
	private final CueStick cueStick;
	private final List<Ball> balls;

	private static final double MAX_DISTANCE = 1500;
	private static final double STEP = 1;

	private double distance = 0;

	public Raycast(JGEngine engine,
			CueBall cueBall, CueStick cueStick,
			List<Ball> balls) {

		this.engine = engine;
		this.cueBall = cueBall;
		this.cueStick = cueStick;
		this.balls = balls;
	}

	public void update() {

		distance = 0;

		if (balls.stream()
				.anyMatch(Ball::isMoving))
			return;

		double dx = cueStick.getDirectionX();
		double dy = cueStick.getDirectionY();

		double radius = cueBall.getRadius();

		for (double t = 0; t < MAX_DISTANCE; t += STEP) {

			double x = cueBall.x + dx * t;
			double y = cueBall.y + dy * t;

			distance = t;

			// Wall collision
			if (CollisionHandler.intersectsWall(x,
					y, radius))
				return;

			// Ball collision
			for (Ball ball : balls) {

				if (ball == cueBall)
					continue;

				if (CollisionHandler.intersects(x,
						y, radius, ball)) {
					return;
				}
			}
		}
	}

	public void paint() {

		if (cueBall.xspeed != 0
				|| cueBall.yspeed != 0)
			return;

		if (distance == 0)
			return;

		double dx = cueStick.getDirectionX();
		double dy = cueStick.getDirectionY();

		engine.setColor(JGColor.white);

		for (double t = 15; t < distance; t += 12) {

			engine.drawOval(cueBall.x + dx * t,
					cueBall.y + dy * t, 3, 3,
					true, true);
		}
	}

	public double getDistance() {
		return distance;
	}
}