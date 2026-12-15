package lib;

import java.util.Iterator;
import java.util.List;

public class PhysicsEngine {

	private final List<Ball> balls;

	private static final int SUBSTEPS = 8;
	private static final double FRICTION = 0.985;
	private static final double RESTITUTION = 0.90;
	private static final double STOP_THRESHOLD = 0.05;

	private final PoolPockets poolPockets;

	public PhysicsEngine(List<Ball> balls,
			PoolPockets poolPockets) {
		this.balls = balls;
		this.poolPockets = poolPockets;
	}

	public PhysicsEngine(List<Ball> balls) {
		this.balls = balls;
		this.poolPockets = null;
	}

	public void update() {

		double dt = 1.0 / SUBSTEPS;

		for (int step = 0; step < SUBSTEPS; step++) {

			integrate(dt);

			handlePocketCollisions();
			handleWallCollisions();

			handleBallCollisions();

		}

		applyFriction();
	}

	private void integrate(double dt) {

		for (Ball ball : balls) {

			ball.x += ball.xspeed * dt;
			ball.y += ball.yspeed * dt;
		}
	}

	private void handleWallCollisions() {

		for (Ball ball : balls) {
			CollisionHandler.resolveWall(ball);
		}
	}

	private void handleBallCollisions() {

		for (int i = 0; i < balls.size(); i++) {

			for (int j = i + 1; j < balls
					.size(); j++) {

				Ball a = balls.get(i);
				Ball b = balls.get(j);

				if (CollisionHandler.intersects(a,
						b)) {

					CollisionHandler.resolve(a,
							b);
				}
			}
		}
	}

	private void handlePocketCollisions() {
		Iterator<Ball> iterator = balls
				.iterator();

		while (iterator.hasNext()) {
			Ball ball = iterator.next();

			if (poolPockets.checkCollision(
					ball) != null) {
				if (ball instanceof CueBall) {
					ball.x = 350;
					ball.y = 350;

					ball.setVelocity(0, 0);

				} else {
					ball.remove();
					iterator.remove();
				}

			}
		}
	}

	private void applyFriction() {

		for (Ball ball : balls) {

			ball.xspeed *= FRICTION;
			ball.yspeed *= FRICTION;

			if (ball.getSpeed() < STOP_THRESHOLD) {
				ball.setVelocity(0, 0);
			}
		}
	}

	public boolean isAnyBallMoving() {
		return balls.stream()
				.anyMatch(Ball::isMoving);
	}
}