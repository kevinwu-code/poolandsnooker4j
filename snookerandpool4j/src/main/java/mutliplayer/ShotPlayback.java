package mutliplayer;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.TimeUnit;

/** Buffers one remote shot on the game thread; no physics or socket I/O. */
public final class ShotPlayback {
    private static final long DELAY_MS = 100;
    private static final int MAX_PENDING = 32;

    private final Deque<TableSnapshot> pending = new ArrayDeque<>();
    private final long firstArrivalNanos;
    private final long firstElapsedMs;
    private TableSnapshot current;
    private double blend;

    public ShotPlayback(TableSnapshot first, long nowNanos) {
        current = first;
        firstElapsedMs = first.elapsedMs;
        firstArrivalNanos = nowNanos;
    }

    public void add(TableSnapshot snapshot) {
        TableSnapshot newest = pending.isEmpty() ? current : pending.getLast();
        if (snapshot.shotId != newest.shotId || snapshot.elapsedMs < newest.elapsedMs
                || newest.isFinal()) {
            throw new IllegalArgumentException("Out-of-order shot snapshot");
        }
        if (pending.size() == MAX_PENDING) current = pending.removeFirst();
        pending.addLast(snapshot);
    }

    public void advance(long nowNanos) {
        long elapsedMs = TimeUnit.NANOSECONDS.toMillis(nowNanos - firstArrivalNanos);
        long playhead = firstElapsedMs + Math.max(0, elapsedMs - DELAY_MS);
        while (!pending.isEmpty() && pending.getFirst().elapsedMs <= playhead) {
            current = pending.removeFirst();
        }
        TableSnapshot next = following();
        blend = next == current ? 0 : Math.max(0, (double) (playhead - current.elapsedMs)
                / (next.elapsedMs - current.elapsedMs));
    }

    public TableSnapshot current() {
        return current;
    }

    public TableSnapshot following() {
        return pending.isEmpty() ? current : pending.getFirst();
    }

    public double blend() {
        return blend;
    }
}
