package lib;

import jgame.JGObject;
import snooker4j.CollisionsIds;

public class RaycastProbe extends JGObject {

	private boolean collided = false;

	public RaycastProbe(double radius) {

		super("raycastProbe", true, 0, 0,
				CollisionsIds.RAYCAST, null);

		setBBox((int) -radius, (int) -radius,
				(int) (radius * 2),
				(int) (radius * 2));
	}

	@Override
	public void hit(JGObject other) {

		if (other instanceof CueBall)
			return;

		collided = true;
	}

	public boolean hasCollided() {
		return collided;
	}

	public void reset() {
		collided = false;
	}
}