import java.util.List;

/**
 * The shared contract implemented by every question type in the quiz.
 *
 * <p>This interface is the core of the application's polymorphic design:
 * {@link Quiz}, {@link QuizSession}, and the console UI interact only with
 * {@code Question} references, never with concrete implementations such as
 * {@link MultipleChoiceQuestion}, {@link TrueFalseQuestion}, or
 * {@link FillBlankQuestion}. Each implementation decides for itself how to
 * display its prompt and how to validate a student's answer.
 */
public interface Question {

    /**
     * Prints the question prompt and, for question types that have them,
     * the selectable options to standard output.
     */
    void displayQuestion();

    /**
     * Validates a student's raw answer according to this question type's rules.
     *
     * @param answer the text entered by the student; may be {@code null}
     * @return {@code true} if the answer is accepted as correct
     */
    boolean checkAnswer(String answer);

    /**
     * Returns the canonical correct answer shown to the student after a
     * wrong or timed-out attempt.
     *
     * @return the correct answer as display text
     */
    String getCorrectAnswer();

    /**
     * Returns the human-readable question type label, such as
     * {@code "Multiple Choice"} or {@code "True / False"}.
     *
     * @return the type label
     */
    String getQuestionType();

    /**
     * Returns the question prompt text.
     *
     * @return the question text
     */
    String getQuestionText();

    /**
     * Returns the selectable options for question types that present them.
     * Types without options (such as fill-in-the-blank) return an empty list.
     *
     * @return a defensive copy of the option list
     */
    List<String> getOptions();

    /**
     * Returns the category this question belongs to, used by
     * {@link QuizOptions} filtering.
     *
     * @return the question category
     */
    QuestionCategory getCategory();

    /**
     * Returns the difficulty level of this question, used by
     * {@link QuizOptions} filtering.
     *
     * @return the difficulty level
     */
    Difficulty getDifficulty();
}
