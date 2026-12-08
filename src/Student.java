/**
 * A student taking the quiz. Names are sanitized so they cannot break the
 * pipe-delimited history file format.
 */
public class Student {
    private final String name;
    private final String studentId;

    public Student(String name, String studentId) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }

        this.name = sanitize(name.trim());
        this.studentId = sanitize(studentId == null || studentId.isBlank() ? "N/A" : studentId.trim());
    }

    private static String sanitize(String value) {
        return value.replace('|', '/').replace('\r', ' ').replace('\n', ' ');
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDisplayName() {
        return name + " (" + studentId + ")";
    }

    // Matches by ID when either side has one, otherwise by name.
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

    public boolean matches(QuizResult result) {
        return result != null && matches(result.getStudent());
    }
}
