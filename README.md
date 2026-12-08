# CodeQuiz

CodeQuiz is a Java computer-based testing practice application built for CSC 303. It demonstrates interfaces, implementation classes, polymorphism, encapsulation, collections, and console input/output. It ships with two front-ends sharing the same model: an interactive terminal UI and a Swing desktop GUI.

## Highlights

- 18 Java questions across Java Basics, OOP, and Collections
- Multiple choice, true/false, and fill-in-the-blank implementations
- Category and difficulty filters
- Fixed or shuffled question order
- Model-enforced per-question countdown
- Immediate feedback with correct answers
- Per-question countdown reporting
- Session scoring with student and settings snapshots
- Persistent score history with malformed-record, write-error, and read-error reporting
- Answer rules: case-insensitive, whitespace-normalized matching with optional typo tolerance
- Swing GUI front-end alongside the terminal UI
- Dependency-free regression tests
- Slides styled with the LASU logo and full team member list

## OOP Structure

| Type | Responsibility |
|---|---|
| `Question` | Shared contract for every question type |
| `MultipleChoiceQuestion` | Validates a numbered or textual option |
| `TrueFalseQuestion` | Validates true/false aliases |
| `FillBlankQuestion` | Validates normalized answers and aliases |
| `QuizSession` | Owns one student's questions, timer, score, and state |
| `QuestionAttempt` | Records one submitted answer and its outcome |
| `Quiz` | Selects questions and runs the console flow |
| `QuizFrame` | Swing GUI front-end (same model, windowed UI) |
| `AnswerRules` | Answer normalization and typo-tolerance matching |
| `ScoreHistory` | Persists and reloads completed results |

## Prebuilt Executables

Self-contained packages that run without a JDK installed are attached to the [latest GitHub release](https://github.com/Vlex127/csc-303-cbt-practice-quiz/releases/latest):

- `CodeQuiz-linux.zip` — Linux executable with bundled runtime
- `CodeQuiz-windows.zip` — Windows package with bundled runtime and `CodeQuiz.bat` launcher

## Requirements

- JDK 11 or later (only needed to build from source)
- No external Java libraries or frameworks

## Build

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java
```

## Run

Terminal UI:

```bash
java -cp out Main
```

Swing GUI:

```bash
java -cp out QuizFrame
```

Both front-ends share the same model (`QuizSession`, `QuizOptions`, `ScoreHistory`). Follow the menus, choose settings, answer each question, and return to the menu when results are shown.

## Answer Rules

All answers are normalized before comparison — trimmed, internal whitespace collapsed, and case ignored. Fill-in-the-blank questions additionally support **spelling tolerance** (on by default): answers within a small edit distance are accepted, so `Implement` or `encapslation` pass for `implements`/`encapsulation`. Tolerance can be switched off in settings (console option 5, or the GUI checkbox), which requires exact normalized matches. Short answers under 5 characters never get fuzzy matching.

## Test

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java tests/*.java
java -cp out QuizModelTest
```

## Score Storage

Results are saved outside the repository at:

```text
~/.csc303-cbt/quiz-results.txt
```

Malformed saved records are reported when history is displayed; write failures are reported and a result is never marked saved when writing fails.

## Documents

- [`PROJECT_DOCUMENT.docx`](PROJECT_DOCUMENT.docx)
- [`PROJECT_DOCUMENT.pdf`](PROJECT_DOCUMENT.pdf)
- [`SLIDES.pptx`](SLIDES.pptx)
- [`SLIDES.pdf`](SLIDES.pdf)

Repository: https://github.com/Vlex127/csc-303-cbt-practice-quiz
