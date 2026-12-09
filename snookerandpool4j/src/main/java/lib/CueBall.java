package lib;

import jgame.JGColor;
import snooker4j.CollisionsIds;

public class CueBall extends Ball {

	private static final double MAX_SPEED = 25;

	public CueBall(double x, double y,
			double radius) {

		super("cueBall", x, y, radius,
				JGColor.white,
				CollisionsIds.BALL);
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

	@Override
	public void paint() {
		// TODO Auto-generated method stub
		 eng.setColor(JGColor.white);
		 eng.drawOval(x, y, radius * 2, radius * 2, true, true);
	}
}