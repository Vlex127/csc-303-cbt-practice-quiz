import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Owns the complete state of one student's quiz attempt.
 *
 * <p>A session is created from a {@link Student}, {@link QuizOptions}, and an
 * ordered list of {@link Question} objects. It enforces a strict lifecycle —
 * {@link #start()}, then repeated {@link #submitAnswer(String)} and
 * {@link #moveNext()} cycles, ending in {@link #isComplete()}. Each question
 * gets its own {@link QuizTimer}; a submission after expiry is recorded as a
 * timeout rather than evaluated normally. All questions are accessed through
 * the {@code Question} interface, demonstrating polymorphic dispatch.
 */
public final class QuizSession {
    private final Student student;
    private final QuizOptions options;
    private final List<Question> questions;
    private final List<QuestionAttempt> attempts = new ArrayList<>();

    private int currentIndex;
    private int score;
    private QuizTimer timer;
    private boolean started;
    private boolean currentQuestionAnswered;
    private boolean complete;

    /**
     * Creates a session for the given student, options, and questions.
     *
     * @param student   the student taking the quiz; must not be {@code null}
     * @param options   quiz settings; must not be {@code null} (defensively copied)
     * @param questions the ordered questions; must not be {@code null}, empty,
     *                  or contain {@code null} elements
     * @throws IllegalArgumentException if any argument violates the contract
     */
    public QuizSession(Student student, QuizOptions options, List<Question> questions) {
        if (student == null || options == null || questions == null) {
            throw new IllegalArgumentException("Session arguments cannot be null.");
        }
        if (questions.isEmpty()) {
            throw new IllegalArgumentException("A quiz session needs at least one question.");
        }
        for (Question question : questions) {
            if (question == null) {
                throw new IllegalArgumentException("Questions cannot contain null values.");
            }
        }

        this.student = student;
        this.options = options.copy();
        this.questions = Collections.unmodifiableList(new ArrayList<>(questions));
    }

    /**
     * Starts the session and arms the timer for the first question.
     *
     * @throws IllegalStateException if the session was already started
     */
    public void start() {
        if (started) {
            throw new IllegalStateException("Quiz session has already started.");
        }
        started = true;
        startCurrentQuestion();
    }

    /**
     * Records the student's answer to the current question.
     *
     * <p>If the per-question timer has already expired, the attempt is
     * recorded as timed out and the answer is not evaluated. Otherwise the
     * question's own {@link Question#checkAnswer(String)} decides
     * correctness through polymorphic dispatch. Correct answers increment
     * the score.
     *
     * @param answer the student's raw input; may be {@code null}
     * @return the recorded {@link QuestionAttempt}
     * @throws IllegalStateException if the session has not started, is
     *         complete, or the current question was already answered
     */
    public QuestionAttempt submitAnswer(String answer) {
        ensureActive();
        if (currentQuestionAnswered) {
            throw new IllegalStateException("The current question has already been answered.");
        }

        Question question = getCurrentQuestion();
        boolean timedOut = timer.isExpired();
        boolean correct = !timedOut && question.checkAnswer(answer);
        QuestionAttempt attempt = new QuestionAttempt(
                question, answer, correct, timedOut, timer.getElapsedSeconds());

        attempts.add(attempt);
        currentQuestionAnswered = true;
        if (correct) {
            score++;
        }
        return attempt;
    }

    /**
     * Advances to the next question and restarts the per-question timer.
     *
     * @return {@code true} if another question follows, {@code false} when
     *         the session just became complete
     * @throws IllegalStateException if the session is inactive or the
     *         current question has not been answered yet
     */
    public boolean moveNext() {
        ensureActive();
        if (!currentQuestionAnswered) {
            throw new IllegalStateException("Submit an answer before moving to the next question.");
        }

        if (currentIndex + 1 >= questions.size()) {
            complete = true;
            return false;
        }

        currentIndex++;
        startCurrentQuestion();
        return true;
    }

    /**
     * Returns the question currently being answered.
     *
     * @return the current {@link Question}
     * @throws IllegalStateException if the session is not active
     */
    public Question getCurrentQuestion() {
        ensureActive();
        return questions.get(currentIndex);
    }

    /**
     * Returns the 1-based number of the current question.
     *
     * @return current question number
     * @throws IllegalStateException if the session is not active
     */
    public int getCurrentQuestionNumber() {
        ensureActive();
        return currentIndex + 1;
    }

    /**
     * Returns the total number of questions in this session.
     *
     * @return total question count
     */
    public int getTotalQuestions() {
        return questions.size();
    }

    /**
     * Returns the number of correctly answered questions so far.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Counts attempts that ended in a timeout.
     *
     * @return number of timed-out questions
     */
    public int getTimedOutCount() {
        int count = 0;
        for (QuestionAttempt attempt : attempts) {
            if (attempt.isTimedOut()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Computes the mean response time across all recorded attempts.
     *
     * @return average seconds per answer, or {@code 0.0} if none recorded
     */
    public double getAverageResponseSeconds() {
        if (attempts.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (QuestionAttempt attempt : attempts) {
            total += attempt.getElapsedSeconds();
        }
        return total / attempts.size();
    }

    /**
     * Returns seconds left on the current question's timer.
     *
     * @return remaining seconds, never negative
     * @throws IllegalStateException if the session is not active
     */
    public double getRemainingSeconds() {
        ensureActive();
        return timer.getRemainingSeconds();
    }

    /**
     * Reports whether the current question's timer has expired.
     *
     * @return {@code true} if time is up
     * @throws IllegalStateException if the session is not active
     */
    public boolean isCurrentQuestionExpired() {
        ensureActive();
        return timer.isExpired();
    }

    /**
     * Reports whether the current question already has a recorded answer.
     *
     * @return {@code true} after {@link #submitAnswer(String)} succeeds
     */
    public boolean isCurrentQuestionAnswered() {
        return currentQuestionAnswered;
    }

    /**
     * Reports whether another question remains after the current one.
     *
     * @return {@code true} if the session has a next question
     */
    public boolean hasNextQuestion() {
        return currentIndex + 1 < questions.size();
    }

    /**
     * @return {@code true} once {@link #start()} has been called
     */
    public boolean isStarted() {
        return started;
    }

    /**
     * @return {@code true} when every question has been answered
     */
    public boolean isComplete() {
        return complete;
    }

    /**
     * @return the student this session belongs to
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Returns a defensive copy of this session's quiz options.
     *
     * @return a snapshot of the {@link QuizOptions}
     */
    public QuizOptions getOptions() {
        return options.copy();
    }

    /**
     * Returns an unmodifiable snapshot of all recorded attempts so far.
     *
     * @return copy of the attempt list
     */
    public List<QuestionAttempt> getAttempts() {
        return Collections.unmodifiableList(new ArrayList<>(attempts));
    }

    /**
     * Builds the final {@link QuizResult} for a completed session.
     *
     * @return the result containing student, score, and question count
     * @throws IllegalStateException if the session is not complete
     */
    public QuizResult toResult() {
        if (!complete) {
            throw new IllegalStateException("Quiz session is not complete.");
        }
        return new QuizResult(student, score, questions.size());
    }

    /**
     * Resets the answered flag and starts a fresh {@link QuizTimer} for the
     * current question using the configured time limit.
     */
    private void startCurrentQuestion() {
        timer = new QuizTimer(options.getTimeLimitSeconds());
        timer.start();
        currentQuestionAnswered = false;
    }

    /**
     * Verifies the session is in a state that allows question interaction.
     *
     * @throws IllegalStateException if not started or already complete
     */
    private void ensureActive() {
        if (!started) {
            throw new IllegalStateException("Quiz session has not started.");
        }
        if (complete) {
            throw new IllegalStateException("Quiz session is complete.");
        }
    }
}
