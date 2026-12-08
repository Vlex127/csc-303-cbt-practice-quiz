import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Swing front-end for the quiz. Reuses the same model as the console app —
 * QuizSession owns scoring and timing, so the GUI only renders state and
 * forwards answers. Run with: java -cp out QuizFrame
 */
public class QuizFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final String MENU = "menu";
    private static final String QUIZ = "quiz";
    private static final String RESULT = "result";

    private final Quiz quiz = QuestionBank.createQuiz();
    private final QuizOptions options = new QuizOptions();
    private final ScoreHistory history = new ScoreHistory();
    private Student student = new Student("Guest", "N/A");

    private QuizSession session;
    private final CardLayout cards = new CardLayout();
    private final JPanel cardPanel = new JPanel(cards);

    // Menu widgets
    private final JLabel menuInfo = new JLabel();

    // Quiz widgets
    private final JLabel progressLabel = new JLabel();
    private final JLabel metaLabel = new JLabel();
    private final JTextArea questionArea = new JTextArea();
    private final JPanel answerPanel = new JPanel();
    private final JLabel feedbackLabel = new JLabel(" ");
    private final JLabel timerLabel = new JLabel();
    private final JButton submitButton = new JButton("Submit");
    private final JButton nextButton = new JButton("Next");
    private String pendingAnswer;

    // Result widgets
    private final JLabel resultLabel = new JLabel();

    private final Timer clock = new Timer(200, e -> updateTimer());

    public QuizFrame() {
        super("CodeQuiz — CBT Practice Quiz");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(760, 580);
        setLocationRelativeTo(null);

        cardPanel.add(buildMenuPanel(), MENU);
        cardPanel.add(buildQuizPanel(), QUIZ);
        cardPanel.add(buildResultPanel(), RESULT);
        add(cardPanel);

        clock.start();
        showMenu();
    }

    // ---------- panels ----------

    private JPanel buildMenuPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.insets = new Insets(8, 20, 8, 20);

        JLabel title = new JLabel("Computer-Based Testing Practice Quiz");
        title.setFont(new Font(Font.SERIF, Font.BOLD, 22));
        c.gridy = 0;
        panel.add(title, c);

        menuInfo.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        c.gridy = 1;
        panel.add(menuInfo, c);

        String[] labels = {"Start Quiz", "Settings", "Score History", "Change Student", "Exit"};
        for (int i = 0; i < labels.length; i++) {
            JButton button = new JButton(labels[i]);
            button.setPreferredSize(new Dimension(220, 34));
            final String action = labels[i];
            button.addActionListener(e -> onMenu(action));
            c.gridy = 2 + i;
            panel.add(button, c);
        }
        return panel;
    }

    private JPanel buildQuizPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JPanel top = new JPanel(new BorderLayout());
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT));
        left.add(progressLabel);
        left.add(metaLabel);
        top.add(left, BorderLayout.WEST);
        top.add(timerLabel, BorderLayout.EAST);
        panel.add(top, BorderLayout.NORTH);

        questionArea.setEditable(false);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        questionArea.setBackground(panel.getBackground());
        panel.add(new JScrollPane(questionArea), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(10, 10));
        answerPanel.setLayout(new BoxLayout(answerPanel, BoxLayout.Y_AXIS));
        answerPanel.setBorder(BorderFactory.createTitledBorder("Your answer"));
        bottom.add(answerPanel, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(feedbackLabel);
        buttons.add(submitButton);
        buttons.add(nextButton);
        bottom.add(buttons, BorderLayout.SOUTH);
        panel.add(bottom, BorderLayout.SOUTH);

        submitButton.addActionListener(e -> submitAnswer());
        nextButton.addActionListener(e -> advance());
        return panel;
    }

    private JPanel buildResultPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 20, 10, 20);

        resultLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
        c.gridy = 0;
        panel.add(resultLabel, c);

        JButton back = new JButton("Back to Menu");
        back.setPreferredSize(new Dimension(180, 34));
        back.addActionListener(e -> showMenu());
        c.gridy = 1;
        panel.add(back, c);
        return panel;
    }

    // ---------- navigation ----------

    private void showMenu() {
        session = null;
        clock.stop();
        menuInfo.setText("Student: " + student.getDisplayName()
                + "   |   Saved results: " + history.size()
                + "   |   " + options.getSummary()
                + "   |   Questions ready: " + quiz.countMatchingQuestions(options));
        cards.show(cardPanel, MENU);
    }

    private void onMenu(String action) {
        switch (action) {
            case "Start Quiz": startQuiz(); break;
            case "Settings": showSettings(); break;
            case "Score History": showHistory(); break;
            case "Change Student": changeStudent(); break;
            case "Exit": System.exit(0);
        }
    }

    private void startQuiz() {
        List<Question> selected = quiz.selectQuestions(options);
        if (selected.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No questions match the selected settings.",
                    "CodeQuiz", JOptionPane.WARNING_MESSAGE);
            return;
        }
        session = new QuizSession(student, options, selected);
        session.start();
        showQuestion();
        cards.show(cardPanel, QUIZ);
        clock.start();
    }

    private void showQuestion() {
        Question q = session.getCurrentQuestion();
        progressLabel.setText("Question " + session.getCurrentQuestionNumber()
                + " of " + session.getTotalQuestions());
        metaLabel.setText("  " + q.getCategory().getDisplayName()
                + "  |  " + q.getDifficulty().getDisplayName()
                + "  |  " + q.getQuestionType());
        questionArea.setText(q.getQuestionText());

        answerPanel.removeAll();
        pendingAnswer = null;
        List<String> opts = q.getOptions();
        if (opts.isEmpty()) {
            JTextField field = new JTextField();
            field.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
            answerPanel.add(field);
            answerPanel.revalidate();
            answerPanel.repaint();
        } else {
            ButtonGroup group = new ButtonGroup();
            for (String opt : opts) {
                JRadioButton radio = new JRadioButton(opt);
                radio.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
                radio.addActionListener(e -> pendingAnswer = opt);
                group.add(radio);
                answerPanel.add(radio);
            }
            answerPanel.revalidate();
            answerPanel.repaint();
        }

        feedbackLabel.setText(" ");
        feedbackLabel.setForeground(Color.DARK_GRAY);
        submitButton.setEnabled(true);
        nextButton.setVisible(false);
        updateTimer();
    }

    private void submitAnswer() {
        if (session == null || session.isCurrentQuestionAnswered()) {
            return;
        }
        String answer = pendingAnswer;
        if (answer == null) {
            Component first = answerPanel.getComponent(0);
            if (first instanceof JTextField) {
                answer = ((JTextField) first).getText();
            }
        }
        if (answer == null || answer.isBlank()) {
            feedbackLabel.setText("Enter an answer first.");
            feedbackLabel.setForeground(Color.RED.darker());
            return;
        }

        QuestionAttempt attempt = session.submitAnswer(answer);
        Question q = attempt.getQuestion();
        if (attempt.isCorrect()) {
            feedbackLabel.setText("Correct!");
            feedbackLabel.setForeground(new Color(0, 120, 0));
        } else if (attempt.isTimedOut()) {
            feedbackLabel.setText("Time up! Answer: " + q.getCorrectAnswer());
            feedbackLabel.setForeground(Color.RED.darker());
        } else {
            feedbackLabel.setText("Incorrect. Answer: " + q.getCorrectAnswer());
            feedbackLabel.setForeground(Color.RED.darker());
        }

        submitButton.setEnabled(false);
        nextButton.setVisible(true);
        nextButton.requestFocus();
    }

    private void advance() {
        if (session.moveNext()) {
            showQuestion();
        } else {
            finishQuiz();
        }
    }

    private void finishQuiz() {
        clock.stop();
        QuizResult result = session.toResult();
        if (!history.addResult(result)) {
            System.out.println(history.getLastError());
        }
        resultLabel.setText(String.format(
                "<html><center>%s<br>Score: %d/%d (%.1f%%)<br>%d timed out</center></html>",
                result.getStudent().getDisplayName(),
                result.getScore(), result.getTotalQuestions(),
                result.getPercentage(), session.getTimedOutCount()));
        cards.show(cardPanel, RESULT);
    }

    private void updateTimer() {
        if (session == null || !session.isStarted() || session.isComplete()) {
            timerLabel.setText("");
            return;
        }
        double remaining = session.getRemainingSeconds();
        if (session.isCurrentQuestionAnswered()) {
            timerLabel.setText("answered");
        } else if (remaining <= 0) {
            timerLabel.setText("Time's up!");
            timerLabel.setForeground(Color.RED.darker());
        } else {
            timerLabel.setText(String.format("%.1fs", remaining));
            timerLabel.setForeground(remaining < 5 ? Color.RED.darker() : Color.DARK_GRAY);
        }
    }

    // ---------- dialogs ----------

    private void showSettings() {
        JDialog dialog = new JDialog(this, "Quiz Settings", true);
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JComboBox<String> categoryBox = new JComboBox<>(
                new String[] {"All", "Java Basics", "OOP", "Collections"});
        JComboBox<String> difficultyBox = new JComboBox<>(
                new String[] {"All", "Easy", "Medium", "Hard"});
        JSpinner timeSpinner = new JSpinner(new SpinnerNumberModel(
                options.getTimeLimitSeconds(), 5, 300, 5));
        JCheckBox shuffleBox = new JCheckBox("Shuffle questions", options.isShuffled());
        JCheckBox lenientBox = new JCheckBox("Spelling tolerance (accept minor typos)",
                options.isLenientAnswers());

        panel.add(new JLabel("Category:")); panel.add(categoryBox);
        panel.add(new JLabel("Difficulty:")); panel.add(difficultyBox);
        panel.add(new JLabel("Time limit (sec):")); panel.add(timeSpinner);
        panel.add(new JLabel("")); panel.add(shuffleBox);
        panel.add(new JLabel("")); panel.add(lenientBox);

        JButton ok = new JButton("OK");
        ok.addActionListener(e -> {
            options.setCategory(switch (categoryBox.getSelectedIndex()) {
                case 1 -> QuestionCategory.JAVA_BASICS;
                case 2 -> QuestionCategory.OOP;
                case 3 -> QuestionCategory.COLLECTIONS;
                default -> null;
            });
            options.setDifficulty(switch (difficultyBox.getSelectedIndex()) {
                case 1 -> Difficulty.EASY;
                case 2 -> Difficulty.MEDIUM;
                case 3 -> Difficulty.HARD;
                default -> null;
            });
            options.setTimeLimitSeconds((Integer) timeSpinner.getValue());
            options.setShuffled(shuffleBox.isSelected());
            options.setLenientAnswers(lenientBox.isSelected());
            dialog.dispose();
        });
        panel.add(new JLabel("")); panel.add(ok);

        dialog.setContentPane(panel);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void showHistory() {
        StringBuilder sb = new StringBuilder();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        List<QuizResult> results = history.getResults();
        if (results.isEmpty()) {
            sb.append("No quiz results recorded yet.");
        } else {
            for (int i = 0; i < results.size(); i++) {
                QuizResult r = results.get(i);
                sb.append(i + 1).append(". ").append(r.getStudent().getDisplayName())
                        .append("  —  ").append(r.getScore()).append('/').append(r.getTotalQuestions())
                        .append(" (").append(String.format("%.1f", r.getPercentage())).append("%)")
                        .append("  ").append(r.getCompletedAt().format(fmt)).append('\n');
            }
            double avg = results.stream().mapToDouble(QuizResult::getPercentage).average().orElse(0);
            sb.append("\nAverage: ").append(String.format("%.1f%%", avg));
        }
        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(480, 320));
        JOptionPane.showMessageDialog(this, scroll, "Score History", JOptionPane.PLAIN_MESSAGE);
    }

    private void changeStudent() {
        JTextField nameField = new JTextField(student.getName(), 20);
        JTextField idField = new JTextField(student.getStudentId().equals("N/A") ? "" : student.getStudentId(), 20);
        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
        panel.add(new JLabel("Name:")); panel.add(nameField);
        panel.add(new JLabel("Student ID:")); panel.add(idField);
        int choice = JOptionPane.showConfirmDialog(this, panel, "Change Student",
                JOptionPane.OK_CANCEL_OPTION);
        if (choice == JOptionPane.OK_OPTION) {
            try {
                student = new Student(nameField.getText(), idField.getText());
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuizFrame().setVisible(true));
    }
}
