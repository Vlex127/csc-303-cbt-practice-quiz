import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * A {@link Question} implementation that asks the student to type the missing
 * word or phrase.
 *
 * <p>Answers are normalized before comparison: surrounding whitespace is
 * trimmed, internal whitespace runs collapse to a single space, and case is
 * ignored. The correct answer and every alternate answer are stored in a set
 * of normalized forms, so any listed spelling or phrasing is accepted.
 */
public class FillBlankQuestion implements Question {
    private final String questionText;
    private final String correctAnswer;
    private final QuestionCategory category;
    private final Difficulty difficulty;
    private final Set<String> acceptableAnswers = new HashSet<>();

    /**
     * Creates a fill-in-the-blank question.
     *
     * @param questionText      the prompt containing the blank; must not be blank
     * @param correctAnswer     the canonical answer; must not be blank
     * @param category          the question category; must not be {@code null}
     * @param difficulty        the difficulty level; must not be {@code null}
     * @param alternateAnswers  optional additional accepted answers
     * @throws IllegalArgumentException if required text or metadata is missing
     */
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

    /**
     * Normalizes and stores one acceptable answer, ignoring null or
     * empty-after-normalization values.
     *
     * @param answer the answer variant to register
     */
    private void addAnswer(String answer) {
        if (answer != null) {
            String normalizedAnswer = normalize(answer);
            if (!normalizedAnswer.isEmpty()) {
                acceptableAnswers.add(normalizedAnswer);
            }
        }
    }

    /**
     * Normalizes an answer for comparison: trims, collapses internal
     * whitespace to single spaces, and lowercases using the root locale.
     *
     * @param answer the raw answer text
     * @return the normalized form
     */
    private static String normalize(String answer) {
        return answer.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    /**
     * Prints the question type tag and the prompt text.
     */
    @Override
    public void displayQuestion() {
        System.out.println("[" + getQuestionType() + "] " + questionText);
    }

    /**
     * Accepts the answer when its normalized form is in the set of
     * acceptable answers.
     *
     * @param answer the student's raw input
     * @return {@code true} if the answer matches a registered variant
     */
    @Override
    public boolean checkAnswer(String answer) {
        return answer != null && acceptableAnswers.contains(normalize(answer));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getQuestionType() {
        return "Fill in the Blank";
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
        return Collections.emptyList();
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
