# CodeQuiz

CodeQuiz is a terminal-based Java computer-based testing practice application built for CSC 303. It demonstrates interfaces, implementation classes, polymorphism, encapsulation, collections, and console input/output. Everything runs from the command line; there is no graphical interface.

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
- Dependency-free regression tests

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
| `ScoreHistory` | Persists and reloads completed results |

## Requirements

- JDK 11 or later
- No external Java libraries or frameworks

## Build

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java
```

## Run

```bash
java -cp out Main
```

The application runs interactively in your terminal. Follow the printed menu, choose settings, answer each question, and return to the menu when results are shown.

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

- [`PROJECT_DOCUMENT.md`](PROJECT_DOCUMENT.md)
- [`PROJECT_DOCUMENT.docx`](PROJECT_DOCUMENT.docx)
- [`PROJECT_DOCUMENT.pdf`](PROJECT_DOCUMENT.pdf)
- [`SLIDES.md`](SLIDES.md)
- [`SLIDES.pptx`](SLIDES.pptx)
- [`SLIDES.pdf`](SLIDES.pdf)

Regenerating the Office and PDF files requires `pandoc`, `python-docx`, `python-pptx`, and LibreOffice with Python UNO support:

```bash
pandoc PROJECT_DOCUMENT.md -o PROJECT_DOCUMENT.docx
python tools/format_document.py PROJECT_DOCUMENT.docx
python tools/update_indexes.py PROJECT_DOCUMENT.docx PROJECT_DOCUMENT.pdf

pandoc SLIDES.md --slide-level=1 -t pptx -o SLIDES.pptx
python tools/add_slide_images.py SLIDES.pptx assets/screenshots
python tools/style_slides.py SLIDES.pptx
soffice --headless --convert-to pdf --outdir . SLIDES.pptx
```

Repository: https://github.com/Vlex127/csc-303-cbt-practice-quiz
