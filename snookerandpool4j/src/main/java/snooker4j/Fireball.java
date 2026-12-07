package snooker4j;

import jgame.JGObject;

public class Fireball extends JGObject {

	public Fireball(double x, double y) {
		super(ItemIds.FIREBALL, true, x, y,
				CollisionsIds.FIREBALl,
				ImagesIds.FIREBALL);

		this.yspeed = -4;
		// TODO Auto-generated constructor stub
	}

}
