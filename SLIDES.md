# CodeQuiz

Practice smarter, not longer.

CSC 303 CBT Practice System

Terminal-based Java | OOP demo

# The Problem

- Practice is essential, but manual quizzes are slow to mark.
- Students need timing, scoring, and progress without a graphical setup.
- Simple terminal tools can still give immediate correction.

# The Solution

CodeQuiz turns practice into a guided terminal workflow.

- 18 tagged Java questions
- Three question types behind one contract
- Instant feedback, timing, scoring, and history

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

# Why It Matters

- Faster feedback loop for students
- Clear percentage scoring
- Reusable OOP design for future question types
- One simple terminal workflow on any Java environment

# Roadmap

- File-based question packs
- More question types and explanations
- Student login and exported reports
- Terminal-based score trends

# Team

25 members in `members.md`.

- First implementation maintained by one member
- Group extends testing, features, and presentation

Questions?
