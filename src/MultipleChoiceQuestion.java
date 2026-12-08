import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Multiple-choice question: a prompt plus a fixed set of options.
 * Accepts either the option number or the option text (case-insensitive).
 */
public class MultipleChoiceQuestion implements Question {
    private final String questionText;
    private final String[] options;
    private final int correctOptionIndex;
    private final QuestionCategory category;
    private final Difficulty difficulty;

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

    @Override
    public void displayQuestion() {
        System.out.println("[" + getQuestionType() + "] " + questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }
    }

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

    private boolean matchesOptionText(String answer) {
        return options[correctOptionIndex].equalsIgnoreCase(answer);
    }

    @Override
    public String getCorrectAnswer() {
        return options[correctOptionIndex];
    }

    @Override
    public String getQuestionType() {
        return "Multiple Choice";
    }

    @Override
    public String getQuestionText() {
        return questionText;
    }

    @Override
    public List<String> getOptions() {
        return Arrays.asList(options.clone());
    }

    @Override
    public QuestionCategory getCategory() {
        return category;
    }

    @Override
    public Difficulty getDifficulty() {
        return difficulty;
    }
}
