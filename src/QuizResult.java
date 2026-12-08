import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Immutable record of a completed quiz: who took it, the final score, and
 * when it finished.
 *
 * <p>Instances are serialized to a single pipe-delimited line for storage by
 * {@link ScoreHistory} — {@code name|id|score|total|ISO-datetime} — and
 * parsed back by {@link #fromFileLine(String)}, which returns {@code null}
 * for blank or malformed lines so corrupt records are skipped rather than
 * crashing the application.
 */
public class QuizResult {
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final Student student;
    private final int score;
    private final int totalQuestions;
    private final LocalDateTime completedAt;

    /**
     * Creates a result stamped with the current date and time.
     *
     * @param student        the student who completed the quiz; must not be
     *                       {@code null}
     * @param score          number of correct answers
     * @param totalQuestions number of questions asked
     */
    public QuizResult(Student student, int score, int totalQuestions) {
        this(student, score, totalQuestions, LocalDateTime.now());
    }

    /**
     * Private full constructor enforcing the result invariants.
     *
     * @param student        the student; must not be {@code null}
     * @param score          correct answers; must satisfy
     *                       {@code 0 <= score <= totalQuestions}
     * @param totalQuestions questions asked; must not be negative
     * @param completedAt    completion timestamp; must not be {@code null}
     * @throws IllegalArgumentException if any invariant is violated
     */
    private QuizResult(Student student, int score, int totalQuestions, LocalDateTime completedAt) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (score < 0 || totalQuestions < 0 || score > totalQuestions) {
            throw new IllegalArgumentException("Invalid quiz score.");
        }
        if (completedAt == null) {
            throw new IllegalArgumentException("Completion time cannot be null.");
        }

        this.student = student;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.completedAt = completedAt;
    }

    /**
     * Parses one history-file line back into a {@link QuizResult}.
     *
     * <p>Expected format: {@code name|id|score|total|ISO-8601 datetime}.
     * Any deviation — wrong field count, non-numeric score, bad timestamp —
     * yields {@code null}.
     *
     * @param line a single line from the history file
     * @return the parsed result, or {@code null} if the line is blank or
     *         malformed
     */
    public static QuizResult fromFileLine(String line) {
        if (line == null || line.isBlank()) {
            return null;
        }

        String[] parts = line.split("\\|", -1);
        if (parts.length != 5) {
            return null;
        }

        try {
            Student student = new Student(parts[0], parts[1]);
            int score = Integer.parseInt(parts[2]);
            int totalQuestions = Integer.parseInt(parts[3]);
            LocalDateTime completedAt = LocalDateTime.parse(parts[4]);
            return new QuizResult(student, score, totalQuestions, completedAt);
        } catch (IllegalArgumentException | DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Computes the percentage score.
     *
     * @return {@code score / totalQuestions * 100}, or {@code 0.0} when no
     *         questions were asked
     */
    public double getPercentage() {
        return totalQuestions == 0 ? 0.0 : score * 100.0 / totalQuestions;
    }

    /**
     * @return the student who completed the quiz
     */
    public Student getStudent() {
        return student;
    }

    /**
     * @return number of correct answers
     */
    public int getScore() {
        return score;
    }

    /**
     * @return number of questions asked
     */
    public int getTotalQuestions() {
        return totalQuestions;
    }

    /**
     * @return when the quiz was completed
     */
    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    /**
     * Serializes this result to the pipe-delimited history-file format.
     *
     * @return e.g. {@code "Jane|12345|15|18|2026-12-08T21:30:00"}
     */
    public String toFileLine() {
        return String.join("|",
                student.getName(),
                student.getStudentId(),
                String.valueOf(score),
                String.valueOf(totalQuestions),
                completedAt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }

    /**
     * Prints a formatted summary of this result to standard output.
     */
    public void display() {
        System.out.println("  " + student.getDisplayName());
        System.out.printf("  Score: %d/%d (%.1f%%)%n", score, totalQuestions, getPercentage());
        System.out.println("  Completed: " + completedAt.format(DISPLAY_FORMATTER));
    }
}
