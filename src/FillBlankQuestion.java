import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Fill-in-the-blank question. Answers are normalized (trimmed, whitespace
 * collapsed, lowercased) before comparison, and alternate phrasings can be
 * registered as additional acceptable answers.
 */
public class FillBlankQuestion implements Question {
    private final String questionText;
    private final String correctAnswer;
    private final QuestionCategory category;
    private final Difficulty difficulty;
    private final Set<String> acceptableAnswers = new HashSet<>();

    public FillBlankQuestion(String questionText, String correctAnswer, QuestionCategory category,
                             Difficulty difficulty, String... alternateAnswers) {
        if (questionText == null || questionText.isBlank()) {
            throw new IllegalArgumentException("Question text cannot be empty.");
        }
        if (correctAnswer == null || correctAnswer.isBlank()) {
            throw new IllegalArgumentException("Correct answer cannot be empty.");
        }
        if (category == null || difficulty == null) {
            throw new IllegalArgumentException("Category and difficulty cannot be null.");
        }

        this.questionText = questionText.trim();
        this.correctAnswer = correctAnswer.trim();
        this.category = category;
        this.difficulty = difficulty;
        addAnswer(this.correctAnswer);

        if (alternateAnswers != null) {
            for (String alternateAnswer : alternateAnswers) {
                addAnswer(alternateAnswer);
            }
        }
    }

    private void addAnswer(String answer) {
        if (answer != null) {
            String normalizedAnswer = normalize(answer);
            if (!normalizedAnswer.isEmpty()) {
                acceptableAnswers.add(normalizedAnswer);
            }
        }
    }

    private static String normalize(String answer) {
        return answer.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    @Override
    public void displayQuestion() {
        System.out.println("[" + getQuestionType() + "] " + questionText);
    }

    @Override
    public boolean checkAnswer(String answer) {
        return answer != null && acceptableAnswers.contains(normalize(answer));
    }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    @Override
    public String getQuestionType() {
        return "Fill in the Blank";
    }

    @Override
    public String getQuestionText() {
        return questionText;
    }

    @Override
    public List<String> getOptions() {
        return Collections.emptyList();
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
