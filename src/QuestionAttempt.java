/**
 * Record of one answered question: what was asked, what was submitted,
 * whether it was correct or timed out, and how long it took.
 */
public final class QuestionAttempt {
    private final Question question;
    private final String submittedAnswer;
    private final boolean correct;
    private final boolean timedOut;
    private final double elapsedSeconds;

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

    public Question getQuestion() {
        return question;
    }

    public String getSubmittedAnswer() {
        return submittedAnswer;
    }

    public boolean isCorrect() {
        return correct;
    }

    public boolean isTimedOut() {
        return timedOut;
    }

    public double getElapsedSeconds() {
        return elapsedSeconds;
    }

    public String getOutcome() {
        if (timedOut) {
            return "Timed out";
        }
        return correct ? "Correct" : "Incorrect";
    }
}
