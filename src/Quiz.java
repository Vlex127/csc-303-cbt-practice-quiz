import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * The quiz engine: holds the question bank, filters it through QuizOptions,
 * and runs the interactive console loop. All questions are stored as
 * Question references, so no instanceof checks are needed anywhere.
 */
public class Quiz {
    private final List<Question> questions = new ArrayList<>();

    public void addQuestion(Question question) {
        if (question == null) {
            throw new IllegalArgumentException("Question cannot be null.");
        }
        questions.add(question);
    }

    // Runs one full quiz and returns its result, or null if nothing matches.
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

    // Filters the bank by options and shuffles when requested.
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
