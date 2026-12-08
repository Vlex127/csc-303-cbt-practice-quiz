/**
 * Represents the student taking a quiz.
 *
 * <p>Stores an immutable name and student ID. Input is sanitized so names
 * cannot break the pipe-delimited history file format: {@code |} becomes
 * {@code /} and carriage returns/newlines become spaces. A blank or missing
 * ID is stored as {@code "N/A"}.
 *
 * <p>{@link #matches(Student)} compares two students by ID when either side
 * has a real ID, and falls back to case-insensitive name comparison only
 * when both IDs are {@code "N/A"}.
 */
public class Student {
    private final String name;
    private final String studentId;

    /**
     * Creates a student with a sanitized name and optional ID.
     *
     * @param name      the student's name; must not be null or blank
     * @param studentId the student ID, or {@code null}/blank for {@code "N/A"}
     * @throws IllegalArgumentException if {@code name} is null or blank
     */
    public Student(String name, String studentId) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }

        this.name = sanitize(name.trim());
        this.studentId = sanitize(studentId == null || studentId.isBlank() ? "N/A" : studentId.trim());
    }

    /**
     * Removes characters that would corrupt the pipe-delimited file format.
     *
     * @param value the raw field value
     * @return the sanitized value
     */
    private static String sanitize(String value) {
        return value.replace('|', '/').replace('\r', ' ').replace('\n', ' ');
    }

    /**
     * @return the student's name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the student ID, or {@code "N/A"} when none was provided
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * @return the name followed by the ID in parentheses, for display
     */
    public String getDisplayName() {
        return name + " (" + studentId + ")";
    }

    /**
     * Compares this student with another. If either student has a real ID
     * (not {@code "N/A"}), both must have matching IDs; otherwise names are
     * compared case-insensitively.
     *
     * @param other the student to compare with; may be {@code null}
     * @return {@code true} if the students are considered the same
     */
    public boolean matches(Student other) {
        if (other == null) {
            return false;
        }
        boolean hasId = !"N/A".equalsIgnoreCase(studentId);
        boolean otherHasId = !"N/A".equalsIgnoreCase(other.getStudentId());
        if (hasId || otherHasId) {
            return hasId && otherHasId
                    && studentId.equalsIgnoreCase(other.getStudentId());
        }
        return name.equalsIgnoreCase(other.getName());
    }

    /**
     * Compares this student with the student recorded on a result.
     *
     * @param result the result to compare against; may be {@code null}
     * @return {@code true} if the result belongs to this student
     */
    public boolean matches(QuizResult result) {
        return result != null && matches(result.getStudent());
    }
}
