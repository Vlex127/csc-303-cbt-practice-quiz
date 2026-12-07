# Computer-Based Testing (CBT) Practice Quiz System

Group Project — CSC 303

CodeQuiz: terminal-based Java | Question interface focus

# Introduction / Background

- Students revise with unmarked questions and wait too long for feedback.
- Practice needs timing, scoring, and progress — without extra setup.
- Computer-based testing gives immediate correction on any Java environment.
- Java's console, collections, and file APIs make a dependency-free quiz possible.

# Statement of the Problem

- Manual practice is slow to mark and hard to compare across attempts.
- An object-oriented project must prove the interface is real, not cosmetic.
- If the engine uses type checks everywhere, the `Question` interface becomes decoration.
- Timing and scoring must live in one model, not be copied into every screen.

# Aim and Objectives

**Aim:** design and implement a Java CBT practice application that demonstrates object-oriented programming.

- Define one `Question` interface for every question type
- Implement Multiple Choice, True/False, and Fill-in-the-Blank classes
- Store all types polymorphically in a `List<Question>`
- Evaluate answers through each question's own `checkAnswer()`
- Provide timing, scoring, filters, and persistent score history
- Verify everything with dependency-free automated tests

# The Solution

CodeQuiz turns practice into a guided terminal workflow built around one contract.

- One `Question` interface
- Three implementations: Multiple Choice, True/False, Fill-in-the-Blank
- 18 tagged Java questions
- Instant feedback, timing, scoring, and history

# The Question Interface

The heart of the assignment — one contract every question type must fulfil.

```java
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
```

# Why an Interface?

- Same eight methods for every question type
- Each class keeps its own validation logic
- The engine never checks `instanceof` — it just calls the interface

# Three Implementations, One Contract

| Class | How it checks the answer |
|---|---|
| `MultipleChoiceQuestion` | Accepts a numbered option or the option text |
| `TrueFalseQuestion` | Accepts true/false aliases (yes/no, 1/0) |
| `FillBlankQuestion` | Normalizes typed text and compares against accepted answers |

- Polymorphism in action: `List<Question>` holds all three
- Adding a new question type means writing one class — no engine changes

# Under the Hood

One interface, three implementations, one engine.

`Question` -> `MultipleChoiceQuestion`, `TrueFalseQuestion`, `FillBlankQuestion`

- `QuizSession` owns timing, scoring, attempts, and completion
- Console presentation shares the same model
- `ScoreHistory` persists results safely

# Proof It Works

- Compiles with `javac -Xlint:all`, no warnings
- 12 model tests
- Console smoke test for a full session
- Regression tests for timing, malformed history, validation, and persistence

# Roadmap

- File-based question packs
- More question types and explanations
- Student login and exported reports
- Terminal-based score trends

# Team Members (1 of 2)

- IDOWU, OLAWUNMI FAWAS — 240591101
- IDOWU, OPEOLUWA MATTHEW — 240591102
- IKECHUKWU, CHISOM QUEEN — 240591103
- INEDU, OGAICHA ESTHER — 240591104
- INIOTUH, AKANIMOH GREATEST — 240591105
- IWAKUN, OMOTOJUMI OLUWASEGUN — 240591106
- IWUNO, CHUKWUEBUKA VINCENT — 240591107
- IYANIWURA, GEORGE OLABAMIJI — 240591108
- JAWANDO, OLAMIDE FUAD — 240591109
- JEREMIAH, PREYE DAVID — 240591110
- JOSEPH, NIFEMI ELIZABETH — 240591111
- KALEJAIYE, TEMILADE HALIMAH — 240591112
- KASALI, EMMANUEL DAMILOLA — 240591113

# Team Members (2 of 2)

- KASSIM, OLUWATIMILEHINN ABDULKAREEM — 240591114
- KEHINDE, AYOMIDE OYINDAMOLA — 240591115
- KOLAWOLE, OLAOLUWA ABUBAKAR — 240591116
- KWEGAN, OLUWATOMILADE SEAN — 240591117
- LAMINA, OPEMIPO RIHANAT — 240591118
- LAWAL, SAHAL ADESHAYO — 240591119
- LAWAL, OLUWAFEMI IBRAHIM — 240591120
- LAWAL, TEMITOPE LATEEFAT — 240591121
- LAWAL, ABRAHAM OLUWATAMILORE — 240591122
- LIADI, RILIWAN ABAYOMI — 240591123
- MAJOLAGBE, ADESOPE ALAMEEN — 240591124
- MAKINDE, THEODORE JESUSEUN — 240591125

# Questions?
