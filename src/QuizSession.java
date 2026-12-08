import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * State of one student's quiz attempt: tracks the current question, score,
 * per-question timer, and every recorded attempt. Enforces the lifecycle —
 * start(), then submit/moveNext until complete.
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
        for (Question question : this.questions) {
            question.setLenientAnswers(options.isLenientAnswers());
        }
    }

    public void start() {
        if (started) {
            throw new IllegalStateException("Quiz session has already started.");
        }
        started = true;
        startCurrentQuestion();
    }

    // Records the answer; a late answer is scored as timed out instead.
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

    // Advances to the next question; returns false when the quiz is done.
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

    public Question getCurrentQuestion() {
        ensureActive();
        return questions.get(currentIndex);
    }

    public int getCurrentQuestionNumber() {
        ensureActive();
        return currentIndex + 1;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public int getScore() {
        return score;
    }

    public int getTimedOutCount() {
        int count = 0;
        for (QuestionAttempt attempt : attempts) {
            if (attempt.isTimedOut()) {
                count++;
            }
        }
        return count;
    }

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

    public double getRemainingSeconds() {
        ensureActive();
        return timer.getRemainingSeconds();
    }

    public boolean isCurrentQuestionExpired() {
        ensureActive();
        return timer.isExpired();
    }

    public boolean isCurrentQuestionAnswered() {
        return currentQuestionAnswered;
    }

    public boolean hasNextQuestion() {
        return currentIndex + 1 < questions.size();
    }

    public boolean isStarted() {
        return started;
    }

    public boolean isComplete() {
        return complete;
    }

    public Student getStudent() {
        return student;
    }

    public QuizOptions getOptions() {
        return options.copy();
    }

    public List<QuestionAttempt> getAttempts() {
        return Collections.unmodifiableList(new ArrayList<>(attempts));
    }

    public QuizResult toResult() {
        if (!complete) {
            throw new IllegalStateException("Quiz session is not complete.");
        }
        return new QuizResult(student, score, questions.size());
    }

    // Fresh timer for each question.
    private void startCurrentQuestion() {
        timer = new QuizTimer(options.getTimeLimitSeconds());
        timer.start();
        currentQuestionAnswered = false;
    }

    private void ensureActive() {
        if (!started) {
            throw new IllegalStateException("Quiz session has not started.");
        }
        if (complete) {
            throw new IllegalStateException("Quiz session is complete.");
        }
    }
}
