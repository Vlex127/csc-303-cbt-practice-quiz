/**
 * Immutable record of one answered question within a {@link QuizSession}.
 *
 * <p>Captures the {@link Question} asked, the raw submitted answer, whether
 * it was correct, whether the per-question timer expired first, and how many
 * seconds elapsed before submission. The outcome is derived as
 * {@code "Timed out"}, {@code "Correct"}, or {@code "Incorrect"}.
 */
public final class QuestionAttempt {
    private final Question question;
    private final String submittedAnswer;
    private final boolean correct;
    private final boolean timedOut;
    private final double elapsedSeconds;

    /**
     * Creates an attempt record.
     *
     * @param question        the question that was answered; must not be
     *                        {@code null}
     * @param submittedAnswer the raw answer text; {@code null} is stored as
     *                        an empty string
     * @param correct         whether the answer was judged correct
     * @param timedOut        whether the timer expired before submission
     * @param elapsedSeconds  seconds taken to answer; must not be negative
     * @throws IllegalArgumentException if {@code question} is {@code null} or
     *         {@code elapsedSeconds} is negative
     */
    public QuestionAttempt(Question question, String submittedAnswer, boolean correct,
                           boolean timedOut, double elapsedSeconds) {
        if (question == null) {
            throw new IllegalArgumentException("Question cannot be null.");
        }
        if (elapsedSeconds < 0) {
            throw new IllegalArgumentException("Elapsed time cannot be negative.");
        }

        this.question = question;
        this.submittedAnswer = submittedAnswer == null ? "" : submittedAnswer.trim();
        this.correct = correct;
        this.timedOut = timedOut;
        this.elapsedSeconds = elapsedSeconds;
    }

    /**
     * @return the question that was answered
     */
    public Question getQuestion() {
        return question;
    }

    /**
     * @return the trimmed answer text that was submitted
     */
    public String getSubmittedAnswer() {
        return submittedAnswer;
    }

    /**
     * @return {@code true} if the answer was judged correct
     */
    public boolean isCorrect() {
        return correct;
    }

    /**
     * @return {@code true} if the per-question timer expired before the
     *         answer was submitted
     */
    public boolean isTimedOut() {
        return timedOut;
    }

    /**
     * @return seconds elapsed between the question starting and the answer
     *         being submitted
     */
    public double getElapsedSeconds() {
        return elapsedSeconds;
    }

    /**
     * Derives a human-readable outcome label.
     *
     * @return {@code "Timed out"}, {@code "Correct"}, or {@code "Incorrect"}
     */
    public String getOutcome() {
        if (timedOut) {
            return "Timed out";
        }
        return correct ? "Correct" : "Incorrect";
    }
}
