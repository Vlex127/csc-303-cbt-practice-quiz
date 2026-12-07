import java.util.List;

public interface Question {
    void displayQuestion();

    boolean checkAnswer(String answer);

    String getCorrectAnswer();

    String getQuestionType();

    String getQuestionText();

    List<String> getOptions();

    QuestionCategory getCategory();

    Difficulty getDifficulty();
}
