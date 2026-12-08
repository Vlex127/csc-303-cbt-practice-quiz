/**
 * Factory for the built-in question set.
 *
 * <p>Questions are defined in code rather than loaded from a file, which
 * keeps the application dependency-free. {@link #createQuiz()} returns a
 * {@link Quiz} pre-populated with eighteen questions spanning the
 * {@link QuestionCategory#JAVA_BASICS}, {@link QuestionCategory#OOP}, and
 * {@link QuestionCategory#COLLECTIONS} categories and all three
 * {@link Difficulty} levels. The private constructor prevents instantiation;
 * this is a utility class.
 */
public final class QuestionBank {

    private QuestionBank() {
    }

    /**
     * Builds a {@link Quiz} containing the full built-in question bank.
     *
     * <p>The eighteen questions cover Java basics, object-oriented
     * programming, and collections, using all three question types:
     * six multiple-choice, six true/false, and six fill-in-the-blank.
     *
     * @return a new {@link Quiz} populated with every built-in question
     */
    public static Quiz createQuiz() {
        Quiz quiz = new Quiz();

        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which keyword is used by a class to implement an interface?",
                new String[] {"class", "implements", "extends", "new"},
                2, QuestionCategory.OOP, Difficulty.EASY));

        quiz.addQuestion(new TrueFalseQuestion(
                "A Java interface can contain private instance fields.",
                false, QuestionCategory.OOP, Difficulty.EASY));

        quiz.addQuestion(new FillBlankQuestion(
                "The OOP principle that hides fields and exposes controlled access is __________.",
                "encapsulation", QuestionCategory.OOP, Difficulty.MEDIUM));

        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which keyword prevents a field from being reassigned after construction?",
                new String[] {"static", "final", "void", "abstract"},
                2, QuestionCategory.JAVA_BASICS, Difficulty.MEDIUM));

        quiz.addQuestion(new TrueFalseQuestion(
                "Java is a statically typed language.",
                true, QuestionCategory.JAVA_BASICS, Difficulty.EASY));

        quiz.addQuestion(new FillBlankQuestion(
                "The entry point method of a Java application is __________.",
                "main", QuestionCategory.JAVA_BASICS, Difficulty.EASY,
                "main()", "public static void main"));

        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which collection stores elements in insertion order and allows duplicates?",
                new String[] {"HashSet", "ArrayList", "TreeSet", "Map"},
                2, QuestionCategory.COLLECTIONS, Difficulty.EASY));

        quiz.addQuestion(new TrueFalseQuestion(
                "A HashMap allows duplicate keys.",
                false, QuestionCategory.COLLECTIONS, Difficulty.MEDIUM));

        quiz.addQuestion(new FillBlankQuestion(
                "The Java class used to store questions in this project is __________.",
                "ArrayList", QuestionCategory.COLLECTIONS, Difficulty.MEDIUM, "array list"));

        quiz.addQuestion(new TrueFalseQuestion(
                "A class can implement more than one interface.",
                true, QuestionCategory.OOP, Difficulty.MEDIUM));

        quiz.addQuestion(new FillBlankQuestion(
                "The interface method in this project that evaluates a student's response is __________.",
                "checkAnswer", QuestionCategory.OOP, Difficulty.MEDIUM, "checkAnswer()"));

        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which access modifier makes a field visible only inside its own class?",
                new String[] {"public", "protected", "private", "default"},
                3, QuestionCategory.OOP, Difficulty.EASY));

        quiz.addQuestion(new TrueFalseQuestion(
                "Polymorphism lets a Question variable refer to a MultipleChoiceQuestion object.",
                true, QuestionCategory.OOP, Difficulty.HARD));

        quiz.addQuestion(new FillBlankQuestion(
                "The interface implemented by all question types in this project is __________.",
                "Question", QuestionCategory.OOP, Difficulty.EASY));

        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which collection stores key-value pairs?",
                new String[] {"ArrayList", "HashMap", "LinkedList", "Stack"},
                2, QuestionCategory.COLLECTIONS, Difficulty.EASY));

        quiz.addQuestion(new FillBlankQuestion(
                "The Java keyword used to create a new class instance is __________.",
                "new", QuestionCategory.JAVA_BASICS, Difficulty.EASY));

        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which loop is best when the number of iterations is unknown?",
                new String[] {"for", "while", "switch", "try"},
                2, QuestionCategory.JAVA_BASICS, Difficulty.MEDIUM));

        quiz.addQuestion(new TrueFalseQuestion(
                "An abstract class can be instantiated directly.",
                false, QuestionCategory.OOP, Difficulty.HARD));

        return quiz;
    }
}
