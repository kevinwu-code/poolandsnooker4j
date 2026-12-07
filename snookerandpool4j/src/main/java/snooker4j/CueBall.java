package snooker4j;

import jgame.JGColor;
import jgame.JGObject;

public class CueBall extends JGObject {

	private final double radius;

	public CueBall(double x, double y,
			double radius) {
		super("cueball", true, x, y, 1, null);

		this.radius = radius;
	}

	@Override
	public void paint() {
		eng.setColor(JGColor.white);

		eng.drawOval(x, y, radius * 2, radius * 2,
				true, true);
	}

	@Override
	public void move() {
		// Movement physics will go here later.
	}
}