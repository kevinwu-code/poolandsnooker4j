package lib;

import jgame.JGColor;
import snooker4j.CollisionsIds;

public class CueBall extends Ball {

	private static final double MAX_SPEED = 25;

	public CueBall(double x, double y,
			double radius) {

		super("cueBall", x, y, radius,
				CollisionsIds.BALL,
				JGColor.white);
	}

	public void shoot(double power,
			double angle) {

		if (isMoving())
			return;

		power = Math.max(0, Math.min(1, power));

		double velocity = power * MAX_SPEED;

		setVelocity(velocity * Math.cos(angle),
				velocity * Math.sin(angle));
	}
}