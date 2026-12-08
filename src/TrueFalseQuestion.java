import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * A {@link Question} implementation that presents a statement the student
 * must judge as true or false.
 *
 * <p>Answers are normalized to lowercase and accept several aliases:
 * {@code true}, {@code t}, and {@code 1} assert true; {@code false},
 * {@code f}, and {@code 2} assert false. Any other input is rejected.
 */
public class TrueFalseQuestion implements Question {
    private final String questionText;
    private final boolean correctAnswer;
    private final QuestionCategory category;
    private final Difficulty difficulty;

    /**
     * Creates a true/false question.
     *
     * @param questionText   the statement to judge; must not be blank
     * @param correctAnswer  whether the statement is true
     * @param category       the question category; must not be {@code null}
     * @param difficulty     the difficulty level; must not be {@code null}
     * @throws IllegalArgumentException if the text is blank or category or
     *         difficulty is {@code null}
     */
    public TrueFalseQuestion(String questionText, boolean correctAnswer,
                             QuestionCategory category, Difficulty difficulty) {
        if (questionText == null || questionText.isBlank()) {
            throw new IllegalArgumentException("Question text cannot be empty.");
        }
        if (category == null || difficulty == null) {
            throw new IllegalArgumentException("Category and difficulty cannot be null.");
        }

        this.questionText = questionText.trim();
        this.correctAnswer = correctAnswer;
        this.category = category;
        this.difficulty = difficulty;
    }

    /**
     * Prints the question type tag, the statement, and the two fixed options.
     */
    @Override
    public void displayQuestion() {
        System.out.println("[" + getQuestionType() + "] " + questionText);
        System.out.println("  1. True");
        System.out.println("  2. False");
    }

    /**
     * Accepts true/false aliases ({@code true}, {@code t}, {@code 1},
     * {@code false}, {@code f}, {@code 2}) and compares the asserted value
     * with the correct answer.
     *
     * @param answer the student's raw input
     * @return {@code true} only when the asserted value matches
     */
    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null || answer.isBlank()) {
            return false;
        }

        String normalizedAnswer = answer.trim().toLowerCase(Locale.ROOT);
        if (normalizedAnswer.equals("true") || normalizedAnswer.equals("t") || normalizedAnswer.equals("1")) {
            return correctAnswer;
        }
        if (normalizedAnswer.equals("false") || normalizedAnswer.equals("f") || normalizedAnswer.equals("2")) {
            return !correctAnswer;
        }
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getCorrectAnswer() {
        return correctAnswer ? "True" : "False";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getQuestionType() {
        return "True / False";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getQuestionText() {
        return questionText;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<String> getOptions() {
        return Arrays.asList("True", "False");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public QuestionCategory getCategory() {
        return category;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Difficulty getDifficulty() {
        return difficulty;
    }
}
