package snooker4j;

import jgame.platform.StdGame;

public class GameExample extends StdGame {

	private static final int TILES_X = 50;
	private static final int TILES_SIZE = 8;
	private static final int TILES_Y = 30;
	private Mario m;

	public GameExample() {

		initEngine(TILES_X * TILES_SIZE,
				TILES_Y * TILES_SIZE);

		// TODO Auto-generated constructor stub
	}

	@Override
	public void initCanvas() {
		// TODO Auto-generated method stub
		setCanvasSettings(TILES_SIZE, TILES_Y,
				TILES_X, TILES_SIZE, null, null,
				null);
	}

	@Override
	public void initGame() {

		defineImage(ImagesIds.MARIO,
				ImagesIds.MARIO,
				CollisionsIds.MARIO,
				ImagesIds.MARIO_FILENAME, "-");
		defineImage(ImagesIds.KOOPA,
				ImagesIds.KOOPA,
				CollisionsIds.KOOPA,
				ImagesIds.KOOPA_FILENAME, "-");
		defineImage(ImagesIds.FIREBALL,
				ImagesIds.FIREBALL,
				CollisionsIds.FIREBALl,
				ImagesIds.FIREBALL_FILENAME, "-");
		removeObjects(null, 0);

		m = new Mario(100, 200);

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new GameExample();
	}

	@Override
	public void initNewLife() {
		// TODO Auto-generated method stub
		super.initNewLife();
	}

	@Override
	public void init() {
		// TODO Auto-generated method stub
		super.init();
	}

	private int koopaTick = 0;
	private static final int KOOPA_DELAY = 40;

	@Override
	public void doFrame() {
		// TODO Auto-generated method stub
		super.doFrame();

		if (inGameState("InGame")) {
			koopaTick--;
			if (koopaTick <= 0) {
				new Koopa(random(0,
						TILES_X * TILES_SIZE,
						0.1), 32);
				koopaTick = KOOPA_DELAY;
			}
			if (m != null) {
				if (getKey(key_left)) {
					m.xspeed = -10;

				} else if (getKey(key_right)) {
					m.xspeed = 10;
				} else {
					m.xspeed = 0;

				}

				if (getKey(key_up)) {
					m.yspeed = -1;
				} else if (getKey(key_down)) {
					m.yspeed = 1;
				} else {
					m.yspeed = 0;
				}

				if (getKey(key_fire)
						|| getMouseButton(1)) {
					new Fireball(m.x, m.y);

					clearKey(key_fire);
					clearMouseButton(1);
				}
			}

		}
		moveObjects();
	}

}
