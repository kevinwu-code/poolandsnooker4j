package snooker4j;

import jgame.JGObject;

public class Mario extends JGObject {

	public Mario(double x, double y) {
		super(ItemIds.MARIO, true, x, y,
				CollisionsIds.MARIO,
				ImagesIds.MARIO);
		// TODO Auto-generated constructor stub
	}

}
