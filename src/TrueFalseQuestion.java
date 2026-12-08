import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * True/false question. Accepts aliases: true/t/1 and false/f/2.
 */
public class TrueFalseQuestion implements Question {
    private final String questionText;
    private final boolean correctAnswer;
    private final QuestionCategory category;
    private final Difficulty difficulty;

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

    @Override
    public void displayQuestion() {
        System.out.println("[" + getQuestionType() + "] " + questionText);
        System.out.println("  1. True");
        System.out.println("  2. False");
    }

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

    @Override
    public String getCorrectAnswer() {
        return correctAnswer ? "True" : "False";
    }

    @Override
    public String getQuestionType() {
        return "True / False";
    }

    @Override
    public String getQuestionText() {
        return questionText;
    }

    @Override
    public List<String> getOptions() {
        return Arrays.asList("True", "False");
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
