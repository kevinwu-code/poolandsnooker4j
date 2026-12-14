package lib;

import jgame.JGColor;
import jgame.JGObject;

public class Pocket extends JGObject{

	protected final double radius;
	protected final JGColor color;
	
	public Pocket(String name, double x, double y,
			double radius, JGColor color,
			 int COLLISION_ID) {
		super(name, true, x, y, COLLISION_ID,
				null);
		
		
		this.radius = radius;
		this.color = color;
	}

	@Override
	public void paint() {
		
	}

}
