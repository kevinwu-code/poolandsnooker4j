package lib;

import jgame.JGColor;

public class TestBall extends Ball {

	private final int points;

	public TestBall(double x, double y,
			double radius, JGColor color,
			int points) {

		super("objectBall", x, y, radius, color);

		this.points = points;
	}

	public int getPoints() {
		return points;
	}
}
