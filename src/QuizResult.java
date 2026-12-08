import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * A completed quiz result: student, score, and timestamp. Serializes to a
 * pipe-delimited line (name|id|score|total|datetime) for ScoreHistory;
 * fromFileLine returns null on malformed input so bad records are skipped.
 */
public class QuizResult {
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final Student student;
    private final int score;
    private final int totalQuestions;
    private final LocalDateTime completedAt;

    public QuizResult(Student student, int score, int totalQuestions) {
        this(student, score, totalQuestions, LocalDateTime.now());
    }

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

    public double getPercentage() {
        return totalQuestions == 0 ? 0.0 : score * 100.0 / totalQuestions;
    }

    public Student getStudent() {
        return student;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public String toFileLine() {
        return String.join("|",
                student.getName(),
                student.getStudentId(),
                String.valueOf(score),
                String.valueOf(totalQuestions),
                completedAt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }

    public void display() {
        System.out.println("  " + student.getDisplayName());
        System.out.printf("  Score: %d/%d (%.1f%%)%n", score, totalQuestions, getPercentage());
        System.out.println("  Completed: " + completedAt.format(DISPLAY_FORMATTER));
    }
}
