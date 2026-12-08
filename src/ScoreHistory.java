import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores completed quiz results as one pipe-delimited line per result in
 * ~/.csc303-cbt/quiz-results.txt. Malformed lines are skipped on load with
 * a warning; failed writes are reported via getLastError() and never mark
 * a result as saved.
 */
public class ScoreHistory {
    private static final Path DEFAULT_HISTORY_FILE = Paths.get(
            System.getProperty("user.home"), ".csc303-cbt", "quiz-results.txt");

    private final List<QuizResult> results = new ArrayList<>();
    private final Path historyFile;
    private String lastError;
    private String loadWarning;

    public ScoreHistory() {
        this(DEFAULT_HISTORY_FILE);
    }

    public ScoreHistory(Path historyFile) {
        if (historyFile == null) {
            throw new IllegalArgumentException("History file cannot be null.");
        }
        this.historyFile = historyFile.toAbsolutePath().normalize();
        load();
    }

    public synchronized boolean addResult(QuizResult result) {
        if (result == null) {
            throw new IllegalArgumentException("Result cannot be null.");
        }

        try {
            Path parent = historyFile.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            String line = result.toFileLine() + System.lineSeparator();
            Files.write(historyFile, line.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            results.add(result);
            lastError = null;
            return true;
        } catch (IOException e) {
            String detail = e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
            lastError = detail;
            return false;
        }
    }

    public synchronized void display() {
        System.out.println();
        System.out.println("Score History");
        System.out.println("=============");
        if (loadWarning != null) {
            System.out.println("Warning: " + loadWarning);
        }

        if (results.isEmpty()) {
            System.out.println("No quiz results recorded yet.");
            return;
        }

        for (int i = 0; i < results.size(); i++) {
            System.out.println();
            System.out.println((i + 1) + ".");
            results.get(i).display();
        }

        displaySummary();
    }

    public synchronized int size() {
        return results.size();
    }

    public synchronized List<QuizResult> getResults() {
        return java.util.Collections.unmodifiableList(new ArrayList<>(results));
    }

    public Path getHistoryFile() {
        return historyFile;
    }

    public synchronized String getLastError() {
        return lastError;
    }

    public synchronized String getLoadWarning() {
        return loadWarning;
    }

    private void displaySummary() {
        double totalPercentage = 0.0;
        QuizResult bestResult = results.get(0);

        for (QuizResult result : results) {
            totalPercentage += result.getPercentage();
            if (result.getPercentage() > bestResult.getPercentage()) {
                bestResult = result;
            }
        }

        System.out.println();
        System.out.println("History summary");
        System.out.println("---------------");
        System.out.printf("Average score: %.1f%%%n", totalPercentage / results.size());
        System.out.printf("Best score: %s - %d/%d (%.1f%%)%n",
                bestResult.getStudent().getName(),
                bestResult.getScore(),
                bestResult.getTotalQuestions(),
                bestResult.getPercentage());
    }

    private void load() {
        if (!Files.exists(historyFile)) {
            return;
        }

        try {
            int invalidLines = 0;
            for (String line : Files.readAllLines(historyFile, StandardCharsets.UTF_8)) {
                QuizResult result = QuizResult.fromFileLine(line);
                if (result != null) {
                    results.add(result);
                } else if (!line.isBlank()) {
                    invalidLines++;
                }
            }
            if (invalidLines > 0) {
                loadWarning = invalidLines + " invalid history record(s) were skipped.";
            }
        } catch (IOException e) {
            loadWarning = "Could not load score history: " + e.getMessage();
        }
    }
}
