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
	private Ball target;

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

					target = ball;
					return;
				} else {
					target = null;
				}
			}
		}
	}

	public void paint() {

		if (distance == 0)
			return;

		double dx = cueStick.getDirectionX();
		double dy = cueStick.getDirectionY();

		double radius = cueBall.getRadius();

		double startX = cueBall.x + dx * radius;
		double startY = cueBall.y + dy * radius;

		double endX = cueBall.x + dx * distance;
		double endY = cueBall.y + dy * distance;

		engine.setColor(JGColor.white);

		// Draw trajectory
		engine.drawLine(startX, startY, endX,
				endY);

		if (target != null) {

			double tx = target.x - endX;
			double ty = target.y - endY;

			double magnitude = Math.hypot(tx, ty);

			if (magnitude > 0) {

				double nx = tx / magnitude;
				double ny = ty / magnitude;

				double length = 100;

				engine.drawLine(target.x,
						target.y,
						target.x + nx * length,
						target.y + ny * length);
			}
		}

		// Draw predicted cue ball position
		engine.drawOval(endX, endY, radius * 2,
				radius * 2, false, true);
	}

	public double getDistance() {
		return distance;
	}
}