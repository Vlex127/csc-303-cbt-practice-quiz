/**
 * Per-question countdown based on System.nanoTime() (monotonic, so clock
 * changes can't break it). Armed once via start(); remaining time never
 * goes below zero.
 */
public class QuizTimer {
    private final int timeLimitSeconds;
    private long startNanos;
    private boolean started;

    public QuizTimer(int timeLimitSeconds) {
        if (timeLimitSeconds <= 0) {
            throw new IllegalArgumentException("Time limit must be positive.");
        }
        this.timeLimitSeconds = timeLimitSeconds;
    }

    public void start() {
        if (started) {
            throw new IllegalStateException("Timer has already started.");
        }
        startNanos = System.nanoTime();
        started = true;
    }

    public double getElapsedSeconds() {
        return started ? (System.nanoTime() - startNanos) / 1_000_000_000.0 : 0.0;
    }

    public double getRemainingSeconds() {
        return Math.max(0.0, timeLimitSeconds - getElapsedSeconds());
    }

    public boolean isExpired() {
        return started && getElapsedSeconds() >= timeLimitSeconds;
    }

    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }
}
