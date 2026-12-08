import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Persists and replays completed quiz results as plain text.
 *
 * <p>Results are appended one per line to
 * {@code ~/.csc303-cbt/quiz-results.txt} (or a custom file supplied to the
 * constructor) in the pipe-delimited format produced by
 * {@link QuizResult#toFileLine()}. On startup the file is loaded back; blank
 * lines are ignored, malformed lines are skipped and counted into a load
 * warning, and unreadable files produce a warning rather than a crash.
 * Failed writes never mark a result as saved — {@link #getLastError()}
 * reports the cause to the UI.
 */
public class ScoreHistory {
    private static final Path DEFAULT_HISTORY_FILE = Paths.get(
            System.getProperty("user.home"), ".csc303-cbt", "quiz-results.txt");

    private final List<QuizResult> results = new ArrayList<>();
    private final Path historyFile;
    private String lastError;
    private String loadWarning;

    /**
     * Creates a history backed by the default user-home file.
     */
    public ScoreHistory() {
        this(DEFAULT_HISTORY_FILE);
    }

    /**
     * Creates a history backed by the given file and loads existing records.
     *
     * @param historyFile the file to read and append results to; must not
     *                    be {@code null}
     * @throws IllegalArgumentException if {@code historyFile} is {@code null}
     */
    public ScoreHistory(Path historyFile) {
        if (historyFile == null) {
            throw new IllegalArgumentException("History file cannot be null.");
        }
        this.historyFile = historyFile.toAbsolutePath().normalize();
        load();
    }

    /**
     * Appends a result to the history file and records it in memory.
     *
     * <p>The parent directory is created if missing. The result is added to
     * the in-memory list only after the write succeeds, so a failed write is
     * never reported as saved.
     *
     * @param result the completed quiz result; must not be {@code null}
     * @return {@code true} if the result was written and stored,
     *         {@code false} on I/O failure (see {@link #getLastError()})
     * @throws IllegalArgumentException if {@code result} is {@code null}
     */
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

    /**
     * Prints the full history: any load warning, every stored result, and a
     * summary with average and best percentage scores.
     */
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

    /**
     * @return the number of stored results
     */
    public synchronized int size() {
        return results.size();
    }

    /**
     * Returns an unmodifiable snapshot of all stored results.
     *
     * @return copy of the result list
     */
    public synchronized List<QuizResult> getResults() {
        return java.util.Collections.unmodifiableList(new ArrayList<>(results));
    }

    /**
     * @return the absolute, normalized history file path
     */
    public Path getHistoryFile() {
        return historyFile;
    }

    /**
     * @return the message from the most recent failed write, or {@code null}
     */
    public synchronized String getLastError() {
        return lastError;
    }

    /**
     * @return the warning produced while loading the file (malformed lines
     *         or read failure), or {@code null} if loading was clean
     */
    public synchronized String getLoadWarning() {
        return loadWarning;
    }

    /**
     * Prints average and best scores across all stored results.
     */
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

    /**
     * Reads the history file and populates {@link #results}. Missing files
     * are treated as an empty history; malformed non-blank lines are counted
     * into {@link #loadWarning}; read failures are reported as a warning.
     */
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
