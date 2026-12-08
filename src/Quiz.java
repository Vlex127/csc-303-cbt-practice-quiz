import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * The quiz engine: holds the question bank, filters questions through
 * {@link QuizOptions}, and drives the interactive console quiz loop.
 *
 * <p>Questions are stored as {@link Question} references in an
 * {@link ArrayList}, so the engine never needs {@code instanceof} checks —
 * each question renders and validates itself polymorphically. The engine
 * delegates per-question timing and scoring state to {@link QuizSession}.
 */
public class Quiz {
    private final List<Question> questions = new ArrayList<>();

    /**
     * Adds a question to the bank.
     *
     * @param question the question to add; must not be {@code null}
     * @throws IllegalArgumentException if {@code question} is {@code null}
     */
    public void addQuestion(Question question) {
        if (question == null) {
            throw new IllegalArgumentException("Question cannot be null.");
        }
        questions.add(question);
    }

    /**
     * Runs a full interactive quiz session on the console.
     *
     * <p>Selects matching questions via {@link #selectQuestions(QuizOptions)},
     * then for each question displays it, reads one line of input, submits it
     * to the {@link QuizSession}, prints immediate feedback (including the
     * correct answer on failure or timeout), and reports remaining time.
     *
     * @param scanner  reads student answers from standard input
     * @param student  the student taking the quiz
     * @param options  category/difficulty/order/time-limit settings
     * @return the completed {@link QuizResult}, or {@code null} when no
     *         questions match the selected settings
     * @throws IllegalArgumentException if any argument is {@code null}
     */
    public QuizResult run(Scanner scanner, Student student, QuizOptions options) {
        if (scanner == null || student == null || options == null) {
            throw new IllegalArgumentException("Quiz arguments cannot be null.");
        }

        List<Question> selectedQuestions = selectQuestions(options);
        if (selectedQuestions.isEmpty()) {
            System.out.println();
            System.out.println("No questions match the selected settings.");
            return null;
        }

        QuizSession session = new QuizSession(student, options, selectedQuestions);
        session.start();
        System.out.println();
        System.out.println("=========================================");
        System.out.println("Practice Quiz: " + student.getDisplayName());
        System.out.println("=========================================");
        System.out.println(options.getSummary());

        while (!session.isComplete()) {
            Question question = session.getCurrentQuestion();
            System.out.println();
            System.out.println("Question " + session.getCurrentQuestionNumber()
                    + " of " + session.getTotalQuestions());
            System.out.println("Category: " + question.getCategory().getDisplayName()
                    + " | Difficulty: " + question.getDifficulty().getDisplayName());
            question.displayQuestion();
            System.out.println("Time limit: " + options.getTimeLimitSeconds() + " seconds");
            System.out.print("Your answer: ");

            String answer = scanner.nextLine();
            QuestionAttempt attempt = session.submitAnswer(answer);

            if (attempt.isCorrect()) {
                System.out.println("Correct!");
            } else if (attempt.isTimedOut()) {
                System.out.println("Time up! Correct answer: " + question.getCorrectAnswer());
            } else {
                System.out.println("Incorrect. Correct answer: " + question.getCorrectAnswer());
            }

            if (!attempt.isTimedOut()) {
                System.out.printf("Time remaining: %.1f seconds%n", session.getRemainingSeconds());
            } else {
                System.out.println("Time remaining: 0.0 seconds");
            }
            session.moveNext();
        }

        displayResults(session.getScore(), session.getTotalQuestions());
        return session.toResult();
    }

    /**
     * Counts how many bank questions satisfy the given options.
     *
     * @param options the filters to apply
     * @return number of matching questions
     * @throws IllegalArgumentException if {@code options} is {@code null}
     */
    public int countMatchingQuestions(QuizOptions options) {
        if (options == null) {
            throw new IllegalArgumentException("Options cannot be null.");
        }

        int count = 0;
        for (Question question : questions) {
            if (options.matches(question)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the questions matching the given options, optionally shuffled.
     *
     * @param options the filters and ordering preference
     * @return a new list of matching questions in selection order
     * @throws IllegalArgumentException if {@code options} is {@code null}
     */
    public List<Question> selectQuestions(QuizOptions options) {
        if (options == null) {
            throw new IllegalArgumentException("Options cannot be null.");
        }
        List<Question> selectedQuestions = new ArrayList<>();
        for (Question question : questions) {
            if (options.matches(question)) {
                selectedQuestions.add(question);
            }
        }
        if (options.isShuffled()) {
            Collections.shuffle(selectedQuestions, new Random());
        }
        return selectedQuestions;
    }

    /**
     * Prints the end-of-quiz summary: totals, correct/wrong counts, and
     * percentage score.
     *
     * @param score           number of correct answers
     * @param totalQuestions  number of questions asked
     */
    private void displayResults(int score, int totalQuestions) {
        int wrongAnswers = totalQuestions - score;
        double percentage = score * 100.0 / totalQuestions;

        System.out.println();
        System.out.println("Results");
        System.out.println("=======");
        System.out.println("Total questions: " + totalQuestions);
        System.out.println("Correct answers: " + score);
        System.out.println("Wrong answers:   " + wrongAnswers);
        System.out.printf("Percentage score: %.1f%%%n", percentage);
    }
}
