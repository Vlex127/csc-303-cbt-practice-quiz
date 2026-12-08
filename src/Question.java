import java.util.List;

/**
 * The contract every question type implements. Quiz, QuizSession, and the
 * console UI only ever see this interface — never the concrete classes —
 * which is what makes the question types polymorphic.
 */
public interface Question {
    /** Prints the prompt (and options, where the type has them). */
    void displayQuestion();

    /** Returns true if the student's answer is accepted as correct. */
    boolean checkAnswer(String answer);

    /** The answer shown to the student after a wrong or timed-out attempt. */
    String getCorrectAnswer();

    /** Human-readable type label, e.g. "Multiple Choice". */
    String getQuestionType();

    String getQuestionText();

    /** Selectable options, or an empty list for types without options. */
    List<String> getOptions();

    QuestionCategory getCategory();

    Difficulty getDifficulty();

    /**
     * Toggles typo-tolerant answer matching. Only question types with free
     * text input use it; others ignore it.
     */
    default void setLenientAnswers(boolean lenient) {
    }
}
