/**
 * Quiz configuration: category and difficulty filters, question ordering,
 * and the per-question time limit.
 *
 * <p>A {@code null} category or difficulty means "all" — {@link #matches}
 * only rejects a question when a filter is set and does not equal the
 * question's own category or difficulty. Defaults are shuffled order and a
 * 20-second limit. {@link #copy()} produces a defensive snapshot so a
 * {@link QuizSession} cannot be affected by later settings changes.
 */
public class QuizOptions {
    private QuestionCategory category;
    private Difficulty difficulty;
    private boolean shuffled = true;
    private int timeLimitSeconds = 20;

    /**
     * Creates options with default settings: all categories, all
     * difficulties, shuffled order, 20-second limit.
     */
    public QuizOptions() {
    }

    /**
     * Private copy constructor used by {@link #copy()}.
     *
     * @param source the options to clone
     */
    private QuizOptions(QuizOptions source) {
        category = source.category;
        difficulty = source.difficulty;
        shuffled = source.shuffled;
        timeLimitSeconds = source.timeLimitSeconds;
    }

    /**
     * Creates an independent snapshot of these options.
     *
     * @return a new {@link QuizOptions} with identical settings
     */
    public QuizOptions copy() {
        return new QuizOptions(this);
    }

    /**
     * @return the category filter, or {@code null} for "all categories"
     */
    public QuestionCategory getCategory() {
        return category;
    }

    /**
     * Sets the category filter.
     *
     * @param category the category to require, or {@code null} for "all"
     */
    public void setCategory(QuestionCategory category) {
        this.category = category;
    }

    /**
     * @return the difficulty filter, or {@code null} for "all difficulties"
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /**
     * Sets the difficulty filter.
     *
     * @param difficulty the difficulty to require, or {@code null} for "all"
     */
    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * @return {@code true} if matching questions should be shuffled
     */
    public boolean isShuffled() {
        return shuffled;
    }

    /**
     * Sets whether matching questions are shuffled before the quiz.
     *
     * @param shuffled {@code true} for random order, {@code false} for bank order
     */
    public void setShuffled(boolean shuffled) {
        this.shuffled = shuffled;
    }

    /**
     * @return the per-question time limit in seconds
     */
    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }

    /**
     * Sets the per-question time limit.
     *
     * @param timeLimitSeconds seconds per question; must be between 5 and 300
     * @throws IllegalArgumentException if outside the allowed range
     */
    public void setTimeLimitSeconds(int timeLimitSeconds) {
        if (timeLimitSeconds < 5 || timeLimitSeconds > 300) {
            throw new IllegalArgumentException("Time limit must be between 5 and 300 seconds.");
        }
        this.timeLimitSeconds = timeLimitSeconds;
    }

    /**
     * Tests whether a question passes the category and difficulty filters.
     *
     * @param question the question to test; may be {@code null}
     * @return {@code true} if the question matches the active filters
     */
    public boolean matches(Question question) {
        if (question == null) {
            return false;
        }
        return (category == null || question.getCategory() == category)
                && (difficulty == null || question.getDifficulty() == difficulty);
    }

    /**
     * Formats the current settings as a single display line.
     *
     * @return e.g. {@code "Category: All | Difficulty: Easy | Order: Shuffled | Limit: 20s"}
     */
    public String getSummary() {
        String categoryName = category == null ? "All" : category.getDisplayName();
        String difficultyName = difficulty == null ? "All" : difficulty.getDisplayName();
        String orderName = shuffled ? "Shuffled" : "Fixed";
        return "Category: " + categoryName
                + " | Difficulty: " + difficultyName
                + " | Order: " + orderName
                + " | Limit: " + timeLimitSeconds + "s";
    }
}
