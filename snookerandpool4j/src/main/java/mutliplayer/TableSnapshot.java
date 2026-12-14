package mutliplayer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** A table sampled during a shot (STATE) or when it ends (END). */
public final class TableSnapshot {
    public enum Player {
        HOST, GUEST;

        public Player other() {
            return this == HOST ? GUEST : HOST;
        }
    }

    public static final class BallState {
        public final int id;
        public final double x;
        public final double y;
        public final boolean pocketed;

        public BallState(int id, double x, double y, boolean pocketed) {
            if (id < 0 || !Double.isFinite(x) || !Double.isFinite(y)) {
                throw new IllegalArgumentException("Invalid ball ID or coordinates");
            }
            this.id = id;
            this.x = x;
            this.y = y;
            this.pocketed = pocketed;
        }
    }

    public final long shotId;
    public final long elapsedMs;
    public final Player nextTurn;
    public final List<BallState> balls;

    public TableSnapshot(long shotId, long elapsedMs, Player nextTurn,
            List<BallState> balls) {
        this(shotId, elapsedMs, balls, Objects.requireNonNull(nextTurn));
    }

    public static TableSnapshot duringShot(long shotId, long elapsedMs, List<BallState> balls) {
        return new TableSnapshot(shotId, elapsedMs, balls, null);
    }

    private TableSnapshot(long shotId, long elapsedMs, List<BallState> balls, Player nextTurn) {
        if (shotId < 1 || elapsedMs < 0 || balls.isEmpty()) {
            throw new IllegalArgumentException("Invalid snapshot header or empty table");
        }
        BallState[] byId = new BallState[balls.size()];
        for (BallState ball : balls) {
            if (ball.id >= byId.length || byId[ball.id] != null) {
                throw new IllegalArgumentException("Unexpected or duplicate ball ID");
            }
            if (ball.id == 0 && ball.pocketed) {
                throw new IllegalArgumentException("The cue ball must be respotted");
            }
            byId[ball.id] = ball;
        }
        this.shotId = shotId;
        this.elapsedMs = elapsedMs;
        this.nextTurn = nextTurn;
        this.balls = Collections.unmodifiableList(Arrays.asList(byId));
    }

    public boolean isFinal() {
        return nextTurn != null;
    }

    // STATE <shotId> <elapsedMs> <id,x,y,pocketed> ...
    // END <shotId> <elapsedMs> <nextTurn> <id,x,y,pocketed> ...
    public String encode() {
        StringBuilder line = new StringBuilder(isFinal() ? "END " : "STATE ")
                .append(shotId).append(' ').append(elapsedMs);
        if (isFinal()) line.append(' ').append(nextTurn);
        for (BallState ball : balls) {
            line.append(' ').append(ball.id).append(',').append(ball.x)
                    .append(',').append(ball.y).append(',').append(ball.pocketed);
        }
        return line.toString();
    }

    public static TableSnapshot decode(String line, int expectedBalls) {
        String[] tokens = line.split(" ", -1);
        boolean isFinal = "END".equals(tokens[0]);
        int firstBall = isFinal ? 4 : 3;
        if ((!isFinal && !"STATE".equals(tokens[0])) || tokens.length != firstBall + expectedBalls) {
            throw new IllegalArgumentException("Expected STATE or END with " + expectedBalls + " balls");
        }
        List<BallState> balls = new ArrayList<>(expectedBalls);
        for (int i = firstBall; i < tokens.length; i++) {
            String[] fields = tokens[i].split(",", -1);
            if (fields.length != 4 || !("true".equals(fields[3]) || "false".equals(fields[3]))) {
                throw new IllegalArgumentException("Expected id,x,y,pocketed");
            }
            balls.add(new BallState(Integer.parseInt(fields[0]), Double.parseDouble(fields[1]),
                    Double.parseDouble(fields[2]), Boolean.parseBoolean(fields[3])));
        }
        long shotId = Long.parseLong(tokens[1]);
        long elapsedMs = Long.parseLong(tokens[2]);
        return isFinal ? new TableSnapshot(shotId, elapsedMs, Player.valueOf(tokens[3]), balls)
                : duringShot(shotId, elapsedMs, balls);
    }
}
