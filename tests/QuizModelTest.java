import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

public class QuizModelTest {
    private int passed;

    public static void main(String[] args) throws Exception {
        QuizModelTest test = new QuizModelTest();
        test.multipleChoiceRejectsWrongOptionText();
        test.multipleChoiceHandlesNumericOptionText();
        test.multipleChoiceRejectsDuplicateOptions();
        test.fillBlankAcceptsConfiguredAliases();
        test.quizSessionOwnsScoringAndAttempts();
        test.quizOptionsAreSnapshotted();
        test.questionFiltersReturnExpectedCounts();
        test.timerExpiresAtItsDeadline();
        test.timerStartsOnce();
        test.studentIdentityPrefersId();
        test.scoreHistoryPersistsAndReportsInvalidRecords();
        test.scoreHistoryReportsWriteFailureWithoutDuplicatedPrefix();
        System.out.println("All model tests passed: " + test.passed);
    }

    private void multipleChoiceRejectsWrongOptionText() {
        MultipleChoiceQuestion question = new MultipleChoiceQuestion(
                "Choose the correct answer.",
                new String[] {"Wrong", "Correct", "Also wrong"},
                2, QuestionCategory.OOP, Difficulty.EASY);

        check(question.checkAnswer("2"), "Correct option number should pass.");
        check(question.checkAnswer("Correct"), "Correct option text should pass.");
        check(!question.checkAnswer("Wrong"), "Wrong option text must fail.");
        check(!question.checkAnswer("Also wrong"), "Every wrong option text must fail.");
        passed++;
    }

    private void multipleChoiceHandlesNumericOptionText() {
        MultipleChoiceQuestion question = new MultipleChoiceQuestion(
                "Choose the number.", new String[] {"1", "2", "3"}, 2,
                QuestionCategory.JAVA_BASICS, Difficulty.EASY);

        check(question.checkAnswer("2"), "Exact numeric option text should pass.");
        check(!question.checkAnswer("3"), "A different numeric option text must fail.");
        passed++;
    }

    private void multipleChoiceRejectsDuplicateOptions() {
        boolean rejected = false;
        try {
            new MultipleChoiceQuestion(
                    "Choose one.", new String[] {"Same", "same"}, 1,
                    QuestionCategory.OOP, Difficulty.EASY);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check(rejected, "Duplicate options must be rejected.");
        passed++;
    }

    private void fillBlankAcceptsConfiguredAliases() {
        FillBlankQuestion question = new FillBlankQuestion(
                "Name the entry method.", "main",
                QuestionCategory.JAVA_BASICS, Difficulty.EASY,
                "main()", "public static void main");

        check(question.checkAnswer("MAIN"), "Answers should be case-insensitive.");
        check(question.checkAnswer("main()"), "Configured aliases should pass.");
        check(!question.checkAnswer("start"), "Unconfigured answers should fail.");
        passed++;
    }

    private void quizSessionOwnsScoringAndAttempts() {
        Student student = new Student("Test Student", "T-01");
        QuizOptions options = new QuizOptions();
        Question first = new TrueFalseQuestion(
                "Java is statically typed.", true,
                QuestionCategory.JAVA_BASICS, Difficulty.EASY);
        Question second = new MultipleChoiceQuestion(
                "Pick B.", new String[] {"A", "B", "C"}, 2,
                QuestionCategory.OOP, Difficulty.EASY);
        QuizSession session = new QuizSession(student, options, Arrays.asList(first, second));

        session.start();
        QuestionAttempt firstAttempt = session.submitAnswer("true");
        check(firstAttempt.isCorrect(), "First answer should be correct.");
        check(session.moveNext(), "A second question should be available.");
        QuestionAttempt secondAttempt = session.submitAnswer("A");
        check(!secondAttempt.isCorrect(), "Wrong multiple-choice text should fail.");
        check(!session.moveNext(), "The session should finish after the final answer.");

        QuizResult result = session.toResult();
        check(result.getScore() == 1, "Expected one correct answer.");
        check(result.getTotalQuestions() == 2, "Expected two questions.");
        check(session.getAttempts().size() == 2, "Expected two attempt records.");
        passed++;
    }

    private void quizOptionsAreSnapshotted() {
        QuizOptions options = new QuizOptions();
        options.setCategory(QuestionCategory.OOP);
        options.setTimeLimitSeconds(30);
        Question question = new TrueFalseQuestion(
                "Interfaces define contracts.", true,
                QuestionCategory.OOP, Difficulty.EASY);
        QuizSession session = new QuizSession(
                new Student("Snapshot Student", "S-01"),
                options, Arrays.asList(question));

        options.setCategory(null);
        options.setTimeLimitSeconds(60);
        check(session.getOptions().getCategory() == QuestionCategory.OOP,
                "Session category must not change after creation.");
        check(session.getOptions().getTimeLimitSeconds() == 30,
                "Session timer must not change after creation.");
        passed++;
    }

    private void questionFiltersReturnExpectedCounts() {
        Quiz quiz = QuestionBank.createQuiz();
        QuizOptions options = new QuizOptions();
        check(quiz.countMatchingQuestions(options) == 18,
                "The full question bank should contain 18 questions.");

        options.setCategory(QuestionCategory.JAVA_BASICS);
        options.setDifficulty(Difficulty.HARD);
        check(quiz.countMatchingQuestions(options) == 0,
                "Java Basics and Hard should currently have no matches.");
        passed++;
    }

    private void timerExpiresAtItsDeadline() throws InterruptedException {
        QuizTimer timer = new QuizTimer(1);
        timer.start();
        Thread.sleep(1_100);
        check(timer.isExpired(), "Timer should expire after its deadline.");
        check(timer.getRemainingSeconds() == 0.0,
                "Expired timer should report zero remaining time.");
        passed++;
    }

    private void timerStartsOnce() {
        QuizTimer timer = new QuizTimer(30);
        timer.start();
        boolean rejected = false;
        try {
            timer.start();
        } catch (IllegalStateException e) {
            rejected = true;
        }
        check(rejected, "A timer must not silently reset its deadline.");
        passed++;
    }

    private void studentIdentityPrefersId() {
        Student current = new Student("Same Name", "S-1");
        check(current.matches(new Student("Same Name", "S-1")),
                "Matching IDs should identify the same student.");
        check(!current.matches(new Student("Same Name", "S-2")),
                "A different ID must not match by name alone.");
        passed++;
    }

    private void scoreHistoryPersistsAndReportsInvalidRecords() throws Exception {
        Path directory = Files.createTempDirectory("csc303-history-test");
        Path historyFile = directory.resolve("history.txt");
        try {
            ScoreHistory history = new ScoreHistory(historyFile);
            boolean saved = history.addResult(new QuizResult(
                    new Student("Stored Student", "P-01"), 4, 5));
            check(saved, "History write should succeed.");

            ScoreHistory reloaded = new ScoreHistory(historyFile);
            check(reloaded.size() == 1, "Saved history should reload.");
            Files.writeString(historyFile, "invalid record" + System.lineSeparator(),
                    StandardCharsets.UTF_8, StandardOpenOption.APPEND);
            ScoreHistory withInvalidRecord = new ScoreHistory(historyFile);
            check(withInvalidRecord.size() == 1, "Valid records should survive malformed lines.");
            check(withInvalidRecord.getLoadWarning() != null,
                    "Malformed records should produce a warning.");
            passed++;
        } finally {
            Files.deleteIfExists(historyFile);
            Files.deleteIfExists(directory);
        }
    }

    private void scoreHistoryReportsWriteFailureWithoutDuplicatedPrefix() throws Exception {
        Path directory = Files.createTempDirectory("csc303-history-failure-test");
        Path blocker = directory.resolve("blocker.txt");
        Files.writeString(blocker, "not a directory");
        try {
            ScoreHistory history = new ScoreHistory(blocker.resolve("history.txt"));
            check(!history.addResult(new QuizResult(new Student("Blocked", "B-01"), 1, 1)),
                    "An unwritable path should report failure.");
            check(history.getLastError() != null,
                    "A write failure should expose its reason.");
            check(!history.getLastError().startsWith("Could not save result: Could not save result:"),
                    "The save failure message must not be duplicated.");
            passed++;
        } finally {
            Files.deleteIfExists(blocker);
            Files.deleteIfExists(directory);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
