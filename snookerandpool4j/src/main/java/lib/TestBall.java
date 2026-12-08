package lib;

import jgame.JGColor;
import snooker4j.CollisionsIds;

public class TestBall extends Ball {

	private final int points;

	public TestBall(double x, double y,
			double radius, JGColor color,
			int points) {

		super("objectBall", x, y, radius,
				CollisionsIds.BALL, color);

		this.points = points;
	}

	public int getPoints() {
		return points;
	}
}
