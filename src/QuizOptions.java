/**
 * Quiz settings: category and difficulty filters (null = all), question
 * order, and per-question time limit. copy() gives a defensive snapshot.
 */
public class QuizOptions {
    private QuestionCategory category;
    private Difficulty difficulty;
    private boolean shuffled = true;
    private int timeLimitSeconds = 20;
    private boolean lenientAnswers = true;

    public QuizOptions() {
    }

    private QuizOptions(QuizOptions source) {
        category = source.category;
        difficulty = source.difficulty;
        shuffled = source.shuffled;
        timeLimitSeconds = source.timeLimitSeconds;
        lenientAnswers = source.lenientAnswers;
    }

    public QuizOptions copy() {
        return new QuizOptions(this);
    }

    public QuestionCategory getCategory() {
        return category;
    }

    public void setCategory(QuestionCategory category) {
        this.category = category;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public boolean isShuffled() {
        return shuffled;
    }

    public void setShuffled(boolean shuffled) {
        this.shuffled = shuffled;
    }

    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }

    public void setTimeLimitSeconds(int timeLimitSeconds) {
        if (timeLimitSeconds < 5 || timeLimitSeconds > 300) {
            throw new IllegalArgumentException("Time limit must be between 5 and 300 seconds.");
        }
        this.timeLimitSeconds = timeLimitSeconds;
    }

    public boolean isLenientAnswers() {
        return lenientAnswers;
    }

    // When false, fill-in-the-blank answers must match exactly (after
    // normalization); when true, minor typos are accepted.
    public void setLenientAnswers(boolean lenientAnswers) {
        this.lenientAnswers = lenientAnswers;
    }

    public boolean matches(Question question) {
        if (question == null) {
            return false;
        }
        return (category == null || question.getCategory() == category)
                && (difficulty == null || question.getDifficulty() == difficulty);
    }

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
