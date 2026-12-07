package snooker4j;

import jgame.JGObject;

public class Koopa extends JGObject {

	public Koopa(double x, double y) {
		super(ItemIds.KOOPA, true, x, y,
				CollisionsIds.KOOPA,
				ImagesIds.KOOPA);

		this.yspeed = random(3, 7, 0.1);
		// TODO Auto-generated constructor stub
	}

}
