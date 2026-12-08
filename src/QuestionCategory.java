/** Question categories used for filtering. */
public enum QuestionCategory {
    JAVA_BASICS("Java Basics"),
    OOP("OOP"),
    COLLECTIONS("Collections");

    private final String displayName;

    QuestionCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
