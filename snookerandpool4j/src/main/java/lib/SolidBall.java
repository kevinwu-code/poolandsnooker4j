package lib;

import jgame.JGColor;
import snooker4j.CollisionsIds;

public class SolidBall extends Ball {

	public SolidBall(double x, double y,
			double radius, JGColor color) {
		super("SolidBall", x, y, radius,
				CollisionsIds.BALL, color);
		// TODO Auto-generated constructor stub
	}

}