import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * A {@link Question} implementation that presents a prompt with a fixed set
 * of options and expects the student to choose one.
 *
 * <p>An answer is accepted when it either matches the correct option's text
 * (case-insensitive) or equals the correct option's 1-based number. The
 * constructor enforces that the question text is non-blank, at least two
 * unique non-blank options are supplied, the correct index is in range, and
 * category and difficulty are provided.
 */
public class MultipleChoiceQuestion implements Question {
    private final String questionText;
    private final String[] options;
    private final int correctOptionIndex;
    private final QuestionCategory category;
    private final Difficulty difficulty;

    /**
     * Creates a multiple-choice question.
     *
     * @param questionText       the prompt text; must not be blank
     * @param options            at least two unique, non-blank option strings
     * @param correctOptionIndex the 1-based index of the correct option
     * @param category           the question category; must not be {@code null}
     * @param difficulty         the difficulty level; must not be {@code null}
     * @throws IllegalArgumentException if any argument violates the contract
     */
    public MultipleChoiceQuestion(String questionText, String[] options, int correctOptionIndex,
                                  QuestionCategory category, Difficulty difficulty) {
        if (questionText == null || questionText.isBlank()) {
            throw new IllegalArgumentException("Question text cannot be empty.");
        }
        if (options == null || options.length < 2) {
            throw new IllegalArgumentException("A multiple-choice question needs at least two options.");
        }
        Set<String> normalized = new HashSet<>();
        for (String option : options) {
            if (option == null || option.isBlank()) {
                throw new IllegalArgumentException("Options cannot be empty.");
            }
            if (!normalized.add(option.trim().toLowerCase(Locale.ROOT))) {
                throw new IllegalArgumentException("Options must be unique.");
            }
        }
        if (correctOptionIndex < 1 || correctOptionIndex > options.length) {
            throw new IllegalArgumentException("Correct option index is out of range.");
        }
        if (category == null || difficulty == null) {
            throw new IllegalArgumentException("Category and difficulty cannot be null.");
        }

        this.questionText = questionText.trim();
        this.options = options.clone();
        this.correctOptionIndex = correctOptionIndex - 1;
        this.category = category;
        this.difficulty = difficulty;
    }

    /**
     * Prints the question type tag, the prompt, and each numbered option.
     */
    @Override
    public void displayQuestion() {
        System.out.println("[" + getQuestionType() + "] " + questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }
    }

    /**
     * Accepts the answer when it equals the correct option's text
     * (case-insensitive) or its 1-based option number.
     *
     * @param answer the student's raw input
     * @return {@code true} if the answer identifies the correct option
     */
    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null || answer.isBlank()) {
            return false;
        }

        String trimmedAnswer = answer.trim();
        if (matchesOptionText(trimmedAnswer)) {
            return true;
        }
        try {
            int selectedOption = Integer.parseInt(trimmedAnswer);
            return selectedOption == correctOptionIndex + 1;
        } catch (NumberFormatException ignored) {
            return false;
        }
    }

    /**
     * Checks whether the trimmed answer equals the correct option's text,
     * ignoring case.
     *
     * @param answer the trimmed student answer
     * @return {@code true} on an exact case-insensitive text match
     */
    private boolean matchesOptionText(String answer) {
        return options[correctOptionIndex].equalsIgnoreCase(answer);
    }

    /**
     * Returns the text of the correct option.
     *
     * @return the correct option string
     */
    @Override
    public String getCorrectAnswer() {
        return options[correctOptionIndex];
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getQuestionType() {
        return "Multiple Choice";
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
        return Arrays.asList(options.clone());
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
