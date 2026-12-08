package snooker4j;

import jgame.JGColor;
import jgame.JGObject;

public class Ball extends JGObject {

	private final double radius;
	private JGColor color;

	public Ball(double x, double y, double radius, JGColor color) {
		super("ball", true, x, y, 1, null);
		// TODO Auto-generated constructor stub
		this.radius = radius;
		this.color = color;
	}

	@Override
	public void paint() {
		eng.setColor(color);
		eng.drawOval(x, y, radius * 2, radius * 2, true, true);
		
		eng.setColor(JGColor.white);
		eng.drawOval(x, y, radius, radius, true, true);
	}

	@Override
	public void move() {
		// TODO Auto-generated method stub
		super.move();
	}

}
