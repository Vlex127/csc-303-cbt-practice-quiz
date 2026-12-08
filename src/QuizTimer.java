/**
 * Per-question countdown timer backed by {@link System#nanoTime()}.
 *
 * <p>A timer is armed exactly once via {@link #start()}; before that,
 * elapsed and remaining queries report {@code 0} and expiry is always
 * {@code false}. {@code nanoTime} is used because it is monotonic and
 * immune to wall-clock adjustments. Remaining time is clamped at zero so
 * callers never see negative values.
 */
public class QuizTimer {
    private final int timeLimitSeconds;
    private long startNanos;
    private boolean started;

    /**
     * Creates a timer with the given limit.
     *
     * @param timeLimitSeconds seconds allowed per question; must be positive
     * @throws IllegalArgumentException if {@code timeLimitSeconds} <= 0
     */
    public QuizTimer(int timeLimitSeconds) {
        if (timeLimitSeconds <= 0) {
            throw new IllegalArgumentException("Time limit must be positive.");
        }
        this.timeLimitSeconds = timeLimitSeconds;
    }

    /**
     * Starts the countdown, recording the current monotonic time.
     *
     * @throws IllegalStateException if the timer was already started
     */
    public void start() {
        if (started) {
            throw new IllegalStateException("Timer has already started.");
        }
        startNanos = System.nanoTime();
        started = true;
    }

    /**
     * @return seconds elapsed since {@link #start()}, or {@code 0.0} if the
     *         timer has not started
     */
    public double getElapsedSeconds() {
        return started ? (System.nanoTime() - startNanos) / 1_000_000_000.0 : 0.0;
    }

    /**
     * @return seconds remaining until expiry, clamped at {@code 0.0}
     */
    public double getRemainingSeconds() {
        return Math.max(0.0, timeLimitSeconds - getElapsedSeconds());
    }

    /**
     * @return {@code true} once started and elapsed time has reached the
     *         limit
     */
    public boolean isExpired() {
        return started && getElapsedSeconds() >= timeLimitSeconds;
    }

    /**
     * @return the configured time limit in seconds
     */
    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }
}
