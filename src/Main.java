import java.util.Scanner;

/**
 * Entry point: wires the quiz, options, history, and student together and
 * runs the console menu until the user exits.
 */
public class Main {
    public static void main(String[] args) {
        Quiz quiz = QuestionBank.createQuiz();
        QuizOptions options = new QuizOptions();
        ScoreHistory history = new ScoreHistory();
        Student student = new Student("Guest", "N/A");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                displayWelcome(student, options, quiz, history);
                int choice = ConsoleInput.readInt(scanner, "Select option: ", 1, 5);

                switch (choice) {
                    case 1: {
                        QuizResult result = quiz.run(scanner, student, options);
                        if (result != null) {
                            if (!history.addResult(result)) {
                                System.out.println(history.getLastError());
                            }
                        }
                        ConsoleInput.pressEnter(scanner, "Press Enter to return to the menu...");
                        break;
                    }
                    case 2:
                        configureOptions(scanner, options, quiz);
                        break;
                    case 3:
                        history.display();
                        ConsoleInput.pressEnter(scanner, "Press Enter to return to the menu...");
                        break;
                    case 4:
                        student = changeStudent(scanner);
                        break;
                    case 5:
                        System.out.println("Goodbye!");
                        running = false;
                        break;
                    default:
                        break;
                }
            }
        }
    }

    private static void displayWelcome(Student student, QuizOptions options, Quiz quiz, ScoreHistory history) {
        System.out.println();
        System.out.println("=========================================");
        System.out.println("  Computer-Based Testing Practice Quiz");
        System.out.println("=========================================");
        System.out.println("Current student: " + student.getDisplayName());
        System.out.println("Saved results:   " + history.size());
        System.out.println("Settings:        " + options.getSummary());
        System.out.println("Questions ready: " + quiz.countMatchingQuestions(options));
        System.out.println();
        System.out.println("1. Start practice quiz");
        System.out.println("2. Quiz settings");
        System.out.println("3. View score history");
        System.out.println("4. Change student");
        System.out.println("5. Exit");
    }

    private static void configureOptions(Scanner scanner, QuizOptions options, Quiz quiz) {
        boolean configuring = true;

        while (configuring) {
            System.out.println();
            System.out.println("Quiz Settings");
            System.out.println("=============");
            System.out.println(options.getSummary());
            System.out.println("Matching questions: " + quiz.countMatchingQuestions(options));
            System.out.println();
            System.out.println("1. Toggle random question order");
            System.out.println("2. Set category");
            System.out.println("3. Set difficulty");
            System.out.println("4. Set time limit");
            System.out.println("5. Toggle spelling tolerance");
            System.out.println("6. Back to main menu");

            int choice = ConsoleInput.readInt(scanner, "Select option: ", 1, 6);
            switch (choice) {
                case 1:
                    options.setShuffled(!options.isShuffled());
                    System.out.println("Question order is now "
                            + (options.isShuffled() ? "shuffled." : "fixed."));
                    break;
                case 2:
                    options.setCategory(chooseCategory(scanner));
                    break;
                case 3:
                    options.setDifficulty(chooseDifficulty(scanner));
                    break;
                case 4:
                    int seconds = ConsoleInput.readInt(scanner, "Time limit in seconds (5-300): ", 5, 300);
                    options.setTimeLimitSeconds(seconds);
                    break;
                case 5:
                    options.setLenientAnswers(!options.isLenientAnswers());
                    System.out.println("Spelling tolerance is now "
                            + (options.isLenientAnswers() ? "on (minor typos accepted)." : "off (exact answers only)."));
                    break;
                case 6:
                    configuring = false;
                    break;
                default:
                    break;
            }
        }
    }

    private static QuestionCategory chooseCategory(Scanner scanner) {
        System.out.println();
        System.out.println("Categories");
        System.out.println("1. All categories");
        System.out.println("2. Java Basics");
        System.out.println("3. OOP");
        System.out.println("4. Collections");

        int choice = ConsoleInput.readInt(scanner, "Select option: ", 1, 4);
        switch (choice) {
            case 2:
                return QuestionCategory.JAVA_BASICS;
            case 3:
                return QuestionCategory.OOP;
            case 4:
                return QuestionCategory.COLLECTIONS;
            default:
                return null;
        }
    }

    private static Difficulty chooseDifficulty(Scanner scanner) {
        System.out.println();
        System.out.println("Difficulty Levels");
        System.out.println("1. All difficulties");
        System.out.println("2. Easy");
        System.out.println("3. Medium");
        System.out.println("4. Hard");

        int choice = ConsoleInput.readInt(scanner, "Select option: ", 1, 4);
        switch (choice) {
            case 2:
                return Difficulty.EASY;
            case 3:
                return Difficulty.MEDIUM;
            case 4:
                return Difficulty.HARD;
            default:
                return null;
        }
    }

    private static Student changeStudent(Scanner scanner) {
        String name = ConsoleInput.readRequiredText(scanner, "Student name: ");
        String studentId = ConsoleInput.readText(scanner, "Student ID (optional): ");
        Student updatedStudent = new Student(name, studentId);
        System.out.println("Current student is now " + updatedStudent.getDisplayName());
        return updatedStudent;
    }
}
