/**
 * Question categories used to filter the quiz.
 *
 * <p>Each constant carries a human-readable display name shown in the
 * settings menu, question headers, and {@link QuizOptions#getSummary()}.
 */
public enum QuestionCategory {
    JAVA_BASICS("Java Basics"),
    OOP("OOP"),
    COLLECTIONS("Collections");

    private final String displayName;

    QuestionCategory(String displayName) {
        this.displayName = displayName;
    }

    /**
     * @return the human-readable category label
     */
    public String getDisplayName() {
        return displayName;
    }
}
