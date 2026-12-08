/**
 * Difficulty levels available for quiz questions.
 *
 * <p>Each constant carries a human-readable display name used in menus,
 * question headers, and {@link QuizOptions#getSummary()}.
 */
public enum Difficulty {
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard");

    private final String displayName;

    Difficulty(String displayName) {
        this.displayName = displayName;
    }

    /**
     * @return the human-readable difficulty label
     */
    public String getDisplayName() {
        return displayName;
    }
}
