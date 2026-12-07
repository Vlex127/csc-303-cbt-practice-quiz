::: {custom-style="Title Page Center"}
LAGOS STATE UNIVERSITY, OJO
:::

::: {custom-style="Title Page Center"}
FACULTY OF COMPUTING SCIENCE
:::

::: {custom-style="Title Page Center"}
DEPARTMENT OF COMPUTER SCIENCE
:::

::: {custom-style="Title Page Main"}
CODEQUIZ: A COMPUTER-BASED TESTING PRACTICE QUIZ SYSTEM
:::

::: {custom-style="Title Page Center"}
A PROJECT REPORT SUBMITTED TO THE DEPARTMENT OF COMPUTER SCIENCE, FACULTY OF COMPUTING SCIENCE, LAGOS STATE UNIVERSITY, OJO, IN PARTIAL FULFILMENT OF THE REQUIREMENTS FOR CSC 303
:::

::: {custom-style="Title Page Center"}
CSC 303 GROUP
:::

::: {custom-style="Title Page Small"}
Group members are listed in Appendix C.
:::

::: {custom-style="Title Page Center"}
PROJECT SUPERVISOR: DR AJABE
:::

::: {custom-style="Title Page Center"}
COURSE LECTURER: DR AJABE
:::

::: {custom-style="Title Page Center"}
HEAD OF DEPARTMENT: DR RAJI
:::

::: {custom-style="Title Page Center"}
NOVEMBER 2026
:::

::: {custom-style="Front Heading"}
DECLARATION
:::

We hereby declare that this project titled "CodeQuiz: A Computer-Based Testing Practice Quiz System" was carried out by the CSC 303 group. It is our original work, and all sources used have been acknowledged in the reference list.

**DECLARED BY:**

Name: IWUNO, CHUKWUEBUKA VINCENT (240591107)    Signature: ____________    Date: 8 DECEMBER 2026

Group Representative: IWUNO, CHUKWUEBUKA VINCENT (240591107)    Signature: ____________    Date: 8 DECEMBER 2026

::: {custom-style="Front Heading"}
CERTIFICATION
:::

This is to certify that this project was carried out by the CSC 303 group in the Department of Computer Science, Faculty of Computing Science, Lagos State University, Ojo, for the CSC 303 course.

Project Supervisor: DR AJABE    Signature: ____________    Date: 8 DECEMBER 2026

Course Lecturer: DR AJABE    Signature: ____________    Date: 8 DECEMBER 2026

Group Representative: IWUNO, CHUKWUEBUKA VINCENT (240591107)    Signature: ____________    Date: 8 DECEMBER 2026

::: {custom-style="Front Heading"}
DEDICATION
:::

This project is dedicated to our families, lecturers, classmates, and everyone who supported our learning and encouraged us throughout the CSC 303 course.

::: {custom-style="Front Heading"}
ACKNOWLEDGEMENTS
:::

We thank our course lecturer, project supervisor, and the staff of the Department of Computer Science for their guidance and support. We also appreciate our families, friends, and classmates for their encouragement throughout the project. Any shortcomings that remain are ours.

::: {custom-style="Front Heading"}
ABSTRACT
:::

Students need regular practice with objective questions, but informal revision does not automatically mark answers, measure time, or preserve a record of progress. This project developed CodeQuiz, a terminal-based Java computer-based testing practice application. The system presents multiple-choice, true/false, and fill-in-the-blank questions through one `Question` interface and three concrete implementations, demonstrating polymorphism, encapsulation, abstraction, and collections. A shared `QuizSession` model handles timing, scoring, attempts, and completion. The application includes eighteen tagged Java questions, category and difficulty filters, optional shuffling, per-question time limits, immediate feedback, multiple students, and persistent score history. Reliability work added deadline checks, truthful save reporting, and malformed-record reporting. Testing combined twelve model scenarios and a console smoke test. All tests passed and the project compiled with `javac -Xlint:all` without warnings. The project shows that a small, dependency-free Java application can provide a complete practice workflow while keeping its object-oriented structure clear and extendable.

**Keywords:** computer-based testing, Java, terminal, object-oriented programming, polymorphism, practice quiz, score history

::: {custom-style="Front Heading"}
TABLE OF CONTENTS
:::

[[TOC]]

::: {custom-style="Front Heading"}
LIST OF TABLES
:::

[[LOT]]

::: {custom-style="Front Heading"}
LIST OF FIGURES
:::

[[LOF]]

# CHAPTER ONE: INTRODUCTION

## 1.1 Background to the Study

Digital learning has made it easier for students to revise outside the classroom, but access to content is not the same as effective practice. Objective tests are common in computing courses because they can check definitions, syntax, program behaviour, and conceptual distinctions quickly. When students practise with paper questions or unstructured discussion, however, they often wait too long for feedback and cannot compare one attempt with another. A computer-based testing practice tool reduces that delay by presenting a question, accepting an answer, evaluating it immediately, and recording the result.

Java is a suitable language for such a project because it supports reliable console applications. The Java standard library includes scanner-based console input, collections for storing questions and results, and file APIs for lightweight persistence. These facilities allow a student project to remain dependency-free while still demonstrating a realistic application structure.

CodeQuiz was developed for CSC 303 to demonstrate object-oriented programming through a practical system rather than isolated examples. The central design decision is that every question type implements one `Question` interface. Multiple-choice, true/false, and fill-in-the-blank questions therefore share a common contract while keeping their own validation logic. The quiz engine stores them in a `List<Question>`, calls the interface methods, and never needs to know which concrete class produced the current question. A shared `QuizSession` adds timing, scoring, attempt records, and completion state so that console flow does not duplicate core rules.

The final application goes beyond a minimal quiz. It provides the main menu, quiz settings, per-question time limits, answer feedback, correct answers, session scoring, multiple students, saved score history, and malformed-record reporting. The project also includes automated tests and a documented build process. The result is a small but complete practice environment that remains understandable to other group members.

## 1.2 Statement of the Problem

Students who revise with unmarked questions receive delayed feedback and cannot easily identify weak topics. A simple terminal quiz can provide immediate correction, timing, scoring, and saved progress without requiring a graphical environment.

The academic problem is equally important: an object-oriented project must show that abstraction and polymorphism are doing real work. If a quiz uses long conditional statements to distinguish question types, the interface requirement becomes cosmetic. The system therefore needs a design in which every question type is handled through the same contract, and in which timing and scoring are owned by one model rather than copied into each presentation path.

CodeQuiz addresses these problems by combining a clear question hierarchy with a shared session model and one terminal presentation layer. The console interface preserves a simple entry point and demonstrates that the core model is independent of input and output formatting.

## 1.3 Aim and Objectives of the Project

The aim of this project is to design and implement a Java computer-based testing practice application that demonstrates object-oriented programming and supports reliable self-assessment.

The specific objectives are to:

1. define a `Question` interface that represents the common behaviour of every question type;
2. implement multiple-choice, true/false, and fill-in-the-blank questions as separate classes;
3. store different question types polymorphically in an `ArrayList`;
4. evaluate answers through each question's own `checkAnswer()` method;
5. provide category, difficulty, shuffle, and time-limit controls;
6. calculate and display total questions, correct answers, wrong answers, and percentage score;
7. record attempts and correctness;
8. support multiple students and persistent score history;
9. provide one terminal-based interface;
10. verify the model with dependency-free automated tests.

## 1.4 Significance of the Project

For students, CodeQuiz provides immediate feedback and a record of progress. The result screen shows totals, correct answers, wrong answers, percentage score, and correct answers for missed questions. The history view lists saved sessions and summary statistics, so progress can be reviewed across sessions.

For the course, the project demonstrates interfaces, implementation classes, polymorphism, encapsulation, abstraction, collections, enums, composition, and console input/output in one coherent system. It also shows how session logic can remain independent of presentation.

For future group iterations, the codebase offers a stable foundation. Question content, question types, storage, and presentation can be extended independently. This separation reduces the risk that a new screen or question type will break existing behaviour.

## 1.5 Scope and Delimitation of the Project

The project covers Java objective-question practice for individual students. It includes eighteen questions across Java Basics, Object-Oriented Programming, and Collections, with Easy, Medium, and Hard difficulty levels. It supports multiple local students, a configurable per-question time limit, optional shuffling, immediate feedback, result analytics, answer review, and saved score history.

The project does not provide user authentication, remote accounts, a web interface, or cloud synchronisation. Question content is defined in `QuestionBank` rather than loaded from an external database. The system stores summary results in a local text file and does not retain every answer after the application closes. The timer applies to each question rather than the whole quiz. These boundaries keep the project suitable for a course demonstration and leave clear room for later work.

## 1.6 Operational Definition of Terms

**Computer-based testing (CBT):** The use of software to present questions, collect answers, and evaluate performance.

**Question interface:** The Java contract that declares the operations every question type must provide.

**Polymorphism:** The ability to treat objects of different classes through a shared interface while each object keeps its own behaviour.

**Session:** One quiz attempt, including the selected student, settings, questions, current position, timer, attempts, score, and completion state.

**Immediate feedback:** A response shown directly after an answer is submitted, indicating correctness and the correct answer.

**Score history:** Saved summary records of completed sessions, used to calculate attempts, average, best, latest, and trend information.

**Fill-in-the-blank question:** A question whose answer is typed as text and compared against normalized accepted answers.

## 1.7 Organisation of the Report

The report is organised into five chapters. Chapter One introduces the background, problem, objectives, significance, scope, and key terms. Chapter Two reviews the conceptual, theoretical, and empirical background to computer-based practice, object-oriented design, and feedback. Chapter Three presents the methodology, requirements, architecture, class design, storage design, algorithms, interface design, and testing approach. Chapter Four describes the implementation, test results, and discussion. Chapter Five summarises the project, states conclusions, and recommends further work. References and appendices follow the chapters.

# CHAPTER TWO: LITERATURE REVIEW

## 2.1 Introduction

This chapter reviews the ideas that informed CodeQuiz. It begins with computer-based practice and the role of feedback, then considers object-oriented design and Java console development. The theoretical section explains why repeated retrieval and immediate correction are useful for learning. The empirical section reviews evidence on practice testing, feedback, and educational quiz systems. The chapter ends by identifying the gap that this project addresses.

## 2.2 Conceptual Review

Computer-based testing covers a range of systems, from large examination platforms to small practice tools. A practice tool differs from a formal examination system because its main purpose is learning rather than certification. It should therefore provide low-stakes attempts, fast feedback, clear explanations, and a record that helps the learner decide what to study next.

Immediate feedback is central to this purpose. Hattie and Timperley (2007) describe feedback as information that helps a learner reduce the gap between current performance and a desired goal. In a quiz, feedback can identify whether an answer was correct, show the correct answer, and explain why the answer is right. CodeQuiz provides the first two directly and supports the third through review of the submitted and correct answers.

Object-oriented design provides a second conceptual foundation. A question bank contains objects that behave differently but share a common purpose. If the quiz engine uses type checks for every question, adding a new type requires changes in many places. An interface reverses that dependency: each question class is responsible for its own display text, options, correct answer, and validation. Gamma, Helm, Johnson, and Vlissides (1994) describe the general value of programming to interfaces rather than concrete implementations, and this principle is visible in the `Question` hierarchy.

Java console streams are the presentation technology used for the terminal interface. `Scanner` reads user input, `System.out` writes prompts and feedback, and `ConsoleInput` validates and normalizes common console operations. CodeQuiz keeps scoring and deadlines in `QuizSession` rather than in output formatting.

A third concept is persistence. A practice application becomes more useful when it remembers previous attempts. Full database systems are unnecessary for a course project, but a stable local file can store summary results. The design must still report write failures honestly; a user should not be told that a result was saved when the file operation failed.

## 2.3 Theoretical Framework

The project is informed by two related ideas: test-enhanced learning and feedback theory. Roediger and Karpicke (2006) show that retrieving information through tests can improve long-term retention more than repeated reading alone. This finding supports the use of short practice quizzes rather than passive revision. CodeQuiz does not claim to measure long-term retention, but it applies the same principle by making retrieval the main activity.

Hattie and Timperley (2007) provide a framework for understanding why feedback matters. Effective feedback answers three questions: where the learner is going, how the learner is progressing, and what to do next. CodeQuiz addresses the first two directly through scores, correct-answer highlighting, and performance by topic. The review screen provides the information a learner needs to plan the next step.

The design also reflects a constructivist view of learning, in which learners build understanding through active use rather than passive reception. A quiz that asks students to choose, type, and review answers is more active than reading a list of definitions. The combination of retrieval, feedback, and review therefore provides a practical educational rationale for the system.

## 2.4 Empirical Review

Research on practice testing consistently reports benefits for retrieval and retention. Roediger and Karpicke (2006) found that students who took tests retained more material than students who spent the same time rereading. Later reviews of the testing effect reach similar conclusions across educational settings. This evidence supports the core interaction of CodeQuiz: answer a question, receive feedback, and review the result.

Research on feedback also supports immediate correction. Hattie and Timperley (2007) emphasise that feedback is most useful when it is specific and actionable. A simple "wrong" message is less helpful than a message that shows the correct answer. CodeQuiz therefore displays the submitted answer, the correct answer, the outcome, and the response time in the result review.

Studies of educational quiz systems commonly report that frequent low-stakes assessment improves engagement and helps students identify gaps. Clark and Mayer (2016) argue that well-designed multimedia learning should reduce extraneous load and support active processing. CodeQuiz applies this principle by keeping the question screen focused on the prompt, options, timer, and feedback rather than surrounding it with unnecessary content.

From a software-engineering perspective, empirical work on maintainability supports separating model and presentation. Larman (2004) describes the value of assigning responsibilities to objects that have the information needed to perform a task. CodeQuiz follows this guidance by giving each question responsibility for answer checking and giving `QuizSession` responsibility for timing and scoring.

## 2.5 Research Gap

Existing quiz platforms provide many features, but they are often large, network-dependent, or designed for formal assessment. A small course project needs a transparent implementation that demonstrates object-oriented principles without hiding them behind a framework. There is also a practical gap between trivial console examples and complete practice systems: many introductory examples show answer checking but not shared timing, scoring, session state, filtering, and persistence.

CodeQuiz addresses this gap by providing a compact, dependency-free Java application with a clear question hierarchy, a shared session model, one terminal presentation layer, persistent history, and automated tests. It does not attempt to replace a learning management system. Instead, it demonstrates how a well-structured practice tool can be built and extended within the limits of an undergraduate project.

## 2.6 Summary

This chapter reviewed computer-based practice, feedback, object-oriented design, console interaction, and persistence. The theoretical and empirical literature supports retrieval practice and specific feedback, while software-engineering sources support programming to interfaces and separating responsibilities. These ideas shaped the requirements and architecture described in the next chapter.

# CHAPTER THREE: METHODOLOGY AND SYSTEM ANALYSIS

## 3.1 Design Approach

The project used an iterative design approach. The first stage defined the question model and console flow. The second stage introduced categories, difficulties, timing, multiple students, and persistence. The third stage shared session state across console operations. The final stage focused on reliability, correctness, simplicity, and regression testing.

A model-first approach was used because the assignment is primarily about object-oriented programming. Console input and output were treated as clients of the model rather than as places to store quiz rules. This decision made it possible to test scoring, timing, filtering, and persistence without launching a window.

## 3.2 Requirement Analysis

The functional requirements describe what the system must do for the user. Table 3.1 summarises the implemented requirements.

| ID | Requirement | Status |
|---|---|---|
| FR-01 | Display a welcome banner and main menu | Implemented |
| FR-02 | Present multiple choice, true/false, and fill-in-the-blank questions | Implemented |
| FR-03 | Accept and validate student answers | Implemented |
| FR-04 | Evaluate answers through `checkAnswer()` | Implemented |
| FR-05 | Display score summary with percentage | Implemented |
| FR-06 | Tag questions by category and difficulty | Implemented |
| FR-07 | Filter questions by category and difficulty | Implemented |
| FR-08 | Shuffle question order | Implemented |
| FR-09 | Apply a configurable per-question time limit | Implemented |
| FR-10 | Register and switch between students | Implemented |
| FR-11 | Save, view, and report score history | Implemented |
| FR-12 | Show per-question time information and immediate answer feedback | Implemented |
| FR-13 | Protect active sessions from student and setting changes | Implemented |
| FR-14 | Show the correct answer when an answer is missed | Implemented |

: Table 3.1: Functional Requirements

The non-functional requirements describe quality constraints. The system must use only the Java standard library, compile without warnings, keep the model independent of console output, remain terminal-based, and report persistence failures honestly. Table 3.2 summarises these requirements.

| ID | Requirement | Status |
|---|---|---|
| NFR-01 | Use Java and the standard library only | Implemented |
| NFR-02 | Keep interface and implementations clearly separated | Implemented |
| NFR-03 | Use private fields and controlled public methods | Implemented |
| NFR-04 | Keep source files readable and free of framework dependencies | Implemented |
| NFR-05 | Compile without warnings using `javac -Xlint:all` | Verified |
| NFR-06 | Store history in a lightweight local text file | Implemented |
| NFR-07 | Require no graphical interface | Implemented |
| NFR-08 | Keep terminal presentation on the shared quiz model | Implemented |
| NFR-09 | Support JDK 11 or later | Implemented |
| NFR-10 | Provide clear prompts and validated keyboard input | Implemented |
| NFR-11 | Report malformed records and write failures | Implemented |
| NFR-12 | Include dependency-free model tests | Verified |

: Table 3.2: Non-Functional Requirements

## 3.3 System Architecture

The architecture separates question construction, question selection, session state, persistence, and presentation. `QuestionBank` builds the available questions. `Quiz` filters and orders them for the console. `QuizSession` snapshots the selected student and options, owns the timer and current position, records attempts, and calculates the score. `ScoreHistory` saves and reloads completed results. `Main` is the terminal application entry point.

```text
QuestionBank --> List<Question>
                    +-- MultipleChoiceQuestion
                    +-- TrueFalseQuestion
                    +-- FillBlankQuestion

Main ----> Quiz --------+--> QuizSession --> QuizTimer
                        |         |
                        |         +-------> QuestionAttempt
                        +-------> QuizResult --> ScoreHistory

Main     +-- ConsoleInput
Shared   +-- Student, QuizOptions
```

This structure supports substitution. A question type can be added without changing the session, and console formatting can be changed without changing the scoring rules. The model also remains testable without launching the application.

## 3.4 Class and Object Design

Table 3.3 summarises the main classes and their responsibilities.

| Class | Responsibility |
|---|---|
| `Question` | Declares display, answer checking, correct answer, type, options, category, and difficulty operations. |
| `MultipleChoiceQuestion` | Stores options and a one-based correct option; accepts a number or option text. |
| `TrueFalseQuestion` | Stores a boolean answer and accepts common true/false aliases. |
| `FillBlankQuestion` | Stores normalized accepted answers and supports alternate answers. |
| `QuestionCategory` | Enum for Java Basics, Object-Oriented Programming, and Collections. |
| `Difficulty` | Enum for Easy, Medium, and Hard. |
| `QuizOptions` | Stores category, difficulty, shuffle flag, and time limit; supports immutable snapshots. |
| `QuizTimer` | Measures response time and reports remaining time. |
| `QuizSession` | Owns selected questions, current position, timer, attempts, score, and completion. |
| `QuestionAttempt` | Records the submitted answer, correctness, timeout state, and response time. |
| `Student` | Stores a sanitized student name and identifier. |
| `QuizResult` | Represents one completed result and converts it to a saved line. |
| `ScoreHistory` | Loads, saves, and reports history records at a stable path. |
| `Main` | Runs the terminal menu, student selection, settings, quiz, history, and exit flows. |
| `ConsoleInput` | Reads validated integers, required or optional text, and pauses from the terminal. |

: Table 3.3: Main Classes and Responsibilities

The design uses composition rather than inheritance for session state. A session has a student, options, questions, timer, and attempt records; it is not a subtype of any of them. This keeps the relationships easy to understand and avoids deep inheritance trees.

## 3.5 Data Storage Design

Score history is stored at `~/.csc303-cbt/quiz-results.txt`. Each line contains the student name, student identifier, score, total questions, and completion timestamp. The format is deliberately simple so that records can be inspected without a database tool. `QuizResult` converts between objects and lines, while `ScoreHistory` handles file creation, appending, loading, and error reporting.

The design treats malformed lines as invalid records rather than crashing the application. Valid records still load, and the console reports a warning. Write failures are returned to the caller so that the interface can display an error instead of claiming success. Tests use an injected temporary path, so they never modify the real user history.

## 3.6 System Flow and Algorithms

The main quiz flow is:

1. The application loads saved history and the current student.
2. The user reviews the dashboard or changes the session settings.
3. Starting a session creates a `QuizSession` snapshot of the student, options, and selected questions.
4. The current question is displayed with the remaining time.
5. The user submits an answer.
6. `QuizSession` checks the deadline before evaluating the answer.
7. The question's `checkAnswer()` method decides correctness.
8. A `QuestionAttempt` is recorded with the answer, outcome, timeout state, and response time.
9. Feedback is displayed and the next question is prepared.
10. After the final question, the session is completed and a `QuizResult` is produced.
11. `ScoreHistory` saves the result when the file write succeeds.

The timer algorithm records a start time and a deadline. Remaining time is calculated from the current time rather than by decrementing a counter, which avoids drift. The score algorithm counts correct attempts only; timed-out and incorrect attempts both count as wrong. The history algorithm loads valid records, ignores malformed lines, reports skipped-record warnings, and calculates average percentage and best percentage for saved results.

## 3.7 User Interface Design

The terminal interface uses a printed welcome banner, numbered menus, clear prompts, and plain-text feedback. The main menu exposes practice, settings, history, student selection, and exit. It displays the current student, saved-result count, active settings, and number of matching questions.

Console input is keyboard-only. `ConsoleInput` re-prompts when an integer is not numeric or is outside the allowed range, and `readRequiredText` re-prompts when required text is blank. Answers to quiz questions are read as lines; each question type validates them and returns correctness feedback. No mouse, screen styling, or separate screens are required.

## 3.8 Testing Methodology

Testing used two levels. Model tests exercised filtering, validation, aliases, scoring, timing, snapshots, student matching, and persistence. A console smoke test drove the menu and quiz flow with scripted input and checked clean exit. Build verification used `javac -Xlint:all`.

The tests use the standard library only. They do not require JUnit or an external test runner. This keeps the project consistent with its dependency-free requirement and makes the test commands easy to reproduce.

## 3.9 Ethical Considerations

The application stores only the student name and identifier that the user enters. It does not collect passwords, contact details, or network data. Results remain on the local machine. The project does not present itself as a formal examination system or as a substitute for academic guidance. Question content is written for practice and does not reproduce confidential course material.

## 3.10 Limitations of the Methodology

The project is evaluated with functional and regression tests rather than a large user study. It does not measure long-term learning gains or compare CodeQuiz with other revision methods. Console tests depend on scripted input matching the current menu structure. These limitations are acceptable for a course project and are addressed in the recommendations.

## 3.11 Summary

This chapter described the iterative design approach, requirements, architecture, class responsibilities, storage format, quiz flow, interface design, testing method, ethics, and limitations. The next chapter describes how these decisions were implemented and presents the results.

# CHAPTER FOUR: SYSTEM IMPLEMENTATION AND RESULTS

## 4.1 Introduction

This chapter describes the implementation of CodeQuiz and presents the evidence used to verify it. It covers the development environment, question hierarchy, session model, terminal interface, history, test results, and discussion.

## 4.2 Development Environment

The project was developed in Java and compiled with `javac -Xlint:all`. It requires JDK 11 or later and uses only the Java standard library. The terminal interface uses `Scanner`, `System.in`, and `System.out`, the model uses collections and enums, and persistence uses the file APIs. The project has no Maven, Gradle, or external runtime dependencies.

The source is organised into a default package because the assignment uses small, directly compiled files. `Main` is the terminal application entry point. Tests are kept in `tests/` and use a separate test runner. Documentation is written in Markdown and converted to DOCX and PDF with Pandoc and LibreOffice.

## 4.3 Implementation of the Question Hierarchy

The `Question` interface declares the operations needed by the quiz engine: display text, type, options, category, difficulty, correct answer, and answer checking. Each concrete class implements these operations differently. `MultipleChoiceQuestion` stores a list of options and a one-based correct option. Its validation accepts either the option number or the exact option text, but it checks exact text before numeric parsing so that an option whose text is itself a number is not misread. Duplicate options are rejected.

`TrueFalseQuestion` stores a boolean answer and accepts several common aliases, including `true`, `false`, `t`, `f`, `1`, and `2`. `FillBlankQuestion` stores normalized accepted answers and supports alternate answers such as "array list" for "ArrayList". Normalization trims whitespace, ignores case, and collapses repeated spaces.

The quiz stores all questions in a `List<Question>` backed by an `ArrayList`. The engine calls `checkAnswer()` through the interface, so adding a new question type does not require a new branch in the session or in the result screen.

## 4.4 Implementation of Session, Timing, and Scoring

`QuizSession` is the authority for one attempt. It receives the student, a copy of the quiz options, and the selected questions. Copying the options is important because it prevents later setting changes from altering an active session. The session keeps the current position, the timer, the attempts, the score, and the completion state.

`QuizTimer` records the start time and calculates the deadline from the configured limit. Before an answer is evaluated, the session checks whether the deadline has passed. A late answer is treated as a timeout even when input arrives after the printed time limit has elapsed. This protects the model from slow terminal responses.

`QuestionAttempt` stores the submitted answer, correctness, timeout state, and response time. The session score is derived from correct attempts. When the session finishes, it produces a `QuizResult` containing the student, score, total questions, and completion time. The result is saved only after a successful file write.

## 4.5 Implementation of the Terminal Interface

The terminal application opens on a welcome banner and main menu. It shows the current student, saved-result count, active settings, matching-question count, and available choices. The main menu starts a quiz, opens settings, views score history, changes student, or exits.

![Figure 4.1: Terminal main menu with current student, settings, progress, and numbered choices](assets/screenshots/dashboard.png){width=6.0in}

The settings screen provides category, difficulty, shuffle, and time controls. It prints the current summary and number of matching questions before each change. Numbered prompts are used throughout, invalid integers are rejected, and out-of-range values are re-requested. Active quiz sessions use snapshots of student and settings so later changes cannot alter scoring for the current session.

![Figure 4.2: Terminal quiz settings with matching-question count](assets/screenshots/settings.png){width=6.0in}

Each quiz screen displays one question at a time. Multiple-choice questions show numbered options and accept an option number or matching option text; true/false questions accept common true/false aliases; fill-in-the-blank questions accept normalized answers and configured alternatives. The output shows question number, total questions, category, difficulty, question type, printed time limit, immediate correctness feedback, correct answer when needed, remaining time, and session score summary at completion.

![Figure 4.3: Terminal question with numbered options and answer prompt](assets/screenshots/quiz.png){width=6.0in}

## 4.6 Implementation of Results, History, and Score Storage

The result section reports total questions, correct answers, wrong answers, percentage score, and correct answers printed for missed questions during the session. This gives the learner a concrete basis for the next practice session.

![Figure 4.4: Terminal result summary with correct, wrong, and percentage totals](assets/screenshots/result.png){width=6.0in}

The history screen prints saved results and summary metrics including average and best percentage. Saved history is read from the local results file and newly completed results are appended only after successful writes. Malformed records or read errors are reported. Write failures are printed plainly and are not reported as saved.

![Figure 4.5: Terminal score history with saved sessions, average, and best score](assets/screenshots/history.png){width=6.0in}

## 4.7 Testing Results

The model suite contains twelve scenarios. It covers scoring, aliases, filters, shuffling, timing, snapshots, student matching, malformed history, and persistence. The console smoke test completes a full quiz with scripted input and exits normally.

| Test Area | Evidence | Result |
|---|---|---|
| Compilation | `javac -Xlint:all` | No warnings |
| Model suite | `QuizModelTest` | 12 scenarios passed |
| Console flow | Scripted menu and quiz input | Exit code 0 |
| Timing | Five-second delayed answer | Marked as timeout |
| Persistence | Temporary history file | Saved, reloaded, and malformed line handled |
| Terminal output | Scripted quiz run | Prompts, feedback, results, and menu shown |

: Table 4.1: Verification Summary

Verification output consists of compiler diagnostics, `QuizModelTest` results, console smoke-test output, inspected terminal transcripts, and terminal screenshots. Screenshots are captured from the running console application; no graphical interface screenshots are used.

## 4.8 Discussion of Findings

The implementation meets the core assignment requirement because the quiz engine works through one `Question` interface. The three question classes share a contract but keep different state and validation rules. The session model keeps terminal output separate from timing, scoring, and completion logic, reducing the chance of presentation code changing quiz rules.

The reliability tests found and corrected several edge cases. Multiple-choice text that looked numeric could be scored incorrectly, duplicate options could create ambiguous answers, a timer could be started twice, and history errors could be reported with a duplicated prefix. These issues were fixed and covered by tests or direct verification.

The terminal interface keeps the practice experience simple and portable, but the project does not claim that visual design alone improves learning. The educational value comes from retrieval, immediate correction, and review. The interface simply makes those actions easier to repeat.

## 4.9 Summary

This chapter described the implementation of the question hierarchy, session model, terminal interface, history, and tests. The results show that the system meets its functional requirements in the shared model and console presentation. The next chapter summarises the project and states its conclusions and recommendations.

# CHAPTER FIVE: SUMMARY, CONCLUSION, AND RECOMMENDATIONS

## 5.1 Introduction

This chapter summarises the project, states the main findings, draws conclusions, and recommends further work.

## 5.2 Summary of the Project

CodeQuiz was developed as a Java computer-based testing practice application for CSC 303. It provides a terminal-based interface driven by a shared model. The model defines a `Question` interface with three implementations, a `QuizSession` for timing and scoring, `QuestionAttempt` records, a `QuizResult`, and a `ScoreHistory` store.

The application supports eighteen tagged questions, category and difficulty filters, optional shuffling, per-question time limits, multiple students, immediate feedback, correct answers, session scoring, saved history, and malformed-record reporting. The project compiles without warnings and includes dependency-free model tests.

## 5.3 Summary of Findings

The project confirmed that an interface-based question hierarchy can support different question types without type checks in the quiz engine. It also showed that a shared session model can serve terminal presentation without duplicating scoring or timing rules.

Testing confirmed that answer validation works for numbered options, option text, true/false aliases, and fill-in-the-blank alternates. Timing tests confirmed that a delayed answer is rejected after the deadline. Persistence tests confirmed that results save and reload and that malformed records do not prevent valid records from loading. Console smoke testing confirmed that scripted terminal sessions finish normally.

The reliability work showed that small edge cases matter. Exact numeric option text, duplicate options, timer double starts, and save-error messages all required explicit handling. These fixes made the application more predictable without changing its core design.

## 5.4 Conclusion

CodeQuiz meets its aim of providing a complete Java practice application while demonstrating object-oriented programming. The `Question` interface and its three implementations satisfy the central assignment requirement, and the shared `QuizSession` shows how polymorphism and composition can support terminal presentation. The application adds usability, feedback, scoring, and history without hiding the model.

The project is not a production examination platform, and it does not claim to measure long-term learning. It is a self-contained practice tool that applies established ideas about retrieval and feedback in a transparent Java implementation. Within that scope, it is complete, tested, and suitable for demonstration.

## 5.5 Recommendations

The following improvements would make the system more useful:

1. Load questions from a CSV or JSON file so that content can change without recompilation.
2. Add explanations for each answer and print them after incorrect responses.
3. Persist full attempt details so that topic trends can be analysed across sessions.
4. Add a whole-quiz timer as an alternative to the per-question timer.
5. Add student login and separate storage for larger groups.
6. Export results to CSV for spreadsheet analysis.
7. Add terminal-based score trends for recent saved results.
8. Conduct a small user study to evaluate usability and learning outcomes.

## 5.6 Contribution of the Project

The project contributes a clear example of interface-based design in a complete application. It shows how a question hierarchy, a session model, persistence, and terminal presentation can fit together without external frameworks. It also provides a reusable test approach and a documented build process for future group members.

## 5.7 Limitations

The project uses local storage and does not support remote accounts. Question content is compiled into the application. The timer is per question, and the history stores summary results rather than every answer. The evaluation is functional rather than experimental, so it does not establish long-term learning gains. These limitations are consistent with the scope of a course project.

## 5.8 Suggestions for Further Research

Further work could compare different feedback styles, such as answer-only feedback versus explanation-based feedback. A study could measure whether score trends change practice behaviour or topic selection. Another study could compare concise and detailed terminal reports for sustained use. These questions go beyond the current project but follow naturally from its design.

## 5.9 Summary

This chapter summarised the project, findings, conclusion, recommendations, contribution, limitations, and further research. CodeQuiz provides a tested, dependency-free practice application that demonstrates the required object-oriented concepts and offers a foundation for later extension.

# REFERENCES

Clark, R. C., & Mayer, R. E. (2016). *e-Learning and the science of instruction: Proven guidelines for consumers and designers of multimedia learning* (4th ed.). Wiley.

Deitel, P., & Deitel, H. (2018). *Java how to program* (11th ed.). Pearson.

Gamma, E., Helm, R., Johnson, R., & Vlissides, J. (1994). *Design patterns: Elements of reusable object-oriented software*. Addison-Wesley.

Hattie, J., & Timperley, H. (2007). The power of feedback. *Review of Educational Research, 77*(1), 81-112.

Larman, C. (2004). *Applying UML and patterns: An introduction to object-oriented analysis and design and iterative development* (3rd ed.). Prentice Hall.

Oracle. (2024). *Java Platform, Standard Edition documentation*. https://docs.oracle.com/en/java/

Oracle. *Java `Scanner` documentation*. https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/Scanner.html

Roediger, H. L., & Karpicke, J. D. (2006). Test-enhanced learning: Taking memory tests improves long-term retention. *Psychological Science, 17*(3), 249-255.

# APPENDIX A: BUILD AND RUN GUIDE

The project requires JDK 11 or later and uses only the Java standard library.

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java
java -cp out Main
```

`Main` starts the terminal application. Compiled classes are written to `out/`, which is ignored by Git.

The automated tests are compiled and run with:

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java tests/*.java
java -cp out QuizModelTest
```

Self-contained executables are included in the submission package so the application runs on machines without a JDK installed.

On Linux, `CodeQuiz-linux.zip` bundles a private Java runtime:

```bash
unzip CodeQuiz-linux.zip
./CodeQuiz/bin/CodeQuiz
```

On Windows, `CodeQuiz-windows.zip` bundles a private Java runtime and a launcher:

```bat
unzip CodeQuiz-windows.zip
CodeQuiz\CodeQuiz.bat
```

Both packages were produced with `jpackage --type app-image` and a bundled JRE from the same sources listed above.

# APPENDIX B: TEST MATRIX

| Test | Input or Method | Expected Result |
|---|---|---|
| Full correct quiz | All correct answers | 100% score |
| Mixed answers | Correct, wrong, blank, and text forms | Correct scoring and validation |
| True/false aliases | `t`, `f`, `1`, `2` | Accepted correctly |
| Fill-blank alternate | `array list` for `ArrayList` | Accepted |
| Filters | Category and difficulty changes | Matching counts update |
| Shuffle | Fixed and shuffled order | Both modes work |
| Timeout | Five-second limit with delayed answer | Marked wrong |
| Empty filter | No matching questions | Message shown without crash |
| Student save | Change student and finish | Result saved under correct name |
| Restart | Reload application | History restored |
| History summary | Multiple saved results | Average and best calculated |
| Blank answer | Blank input for a question | Question marked incorrect; no crash |
| Invalid menu number | Non-numeric or out-of-range menu input | Re-prompted |
| Console flow | Scripted menu and quiz input | Full session; exit code 0 |
| Session snapshot | Change options after session construction | Active session unchanged |
| Malformed history | Invalid line among valid records | Valid records load; warning shown |
| Model suite | `QuizModelTest` | 12 scenarios pass |

: Table B1: Test Matrix

# APPENDIX C: GROUP MEMBERS

| Name | Matriculation Number |
|---|---|
| IDOWU, OLAWUNMI FAWAS | 240591101 |
| IDOWU, OPEOLUWA MATTHEW | 240591102 |
| IKECHUKWU, CHISOM QUEEN | 240591103 |
| INEDU, OGAICHA ESTHER | 240591104 |
| INIOTUH, AKANIMOH GREATEST | 240591105 |
| IWAKUN, OMOTOJUMI OLUWASEGUN | 240591106 |
| IWUNO, CHUKWUEBUKA VINCENT | 240591107 |
| IYANIWURA, GEORGE OLABAMIJI | 240591108 |
| JAWANDO, OLAMIDE FUAD | 240591109 |
| JEREMIAH, PREYE DAVID | 240591110 |
| JOSEPH, NIFEMI ELIZABETH | 240591111 |
| KALEJAIYE, TEMILADE HALIMAH | 240591112 |
| KASALI, EMMANUEL DAMILOLA | 240591113 |
| KASSIM, OLUWATIMILEHINN ABDULKAREEM | 240591114 |
| KEHINDE, AYOMIDE OYINDAMOLA | 240591115 |
| KOLAWOLE, OLAOLUWA ABUBAKAR | 240591116 |
| KWEGAN, OLUWATOMILADE SEAN | 240591117 |
| LAMINA, OPEMIPO RIHANAT | 240591118 |
| LAWAL, SAHAL ADESHAYO | 240591119 |
| LAWAL, OLUWAFEMI IBRAHIM | 240591120 |
| LAWAL, TEMITOPE LATEEFAT | 240591121 |
| LAWAL, ABRAHAM OLUWATAMILORE | 240591122 |
| LIADI, RILIWAN ABAYOMI | 240591123 |
| MAJOLAGBE, ADESOPE ALAMEEN | 240591124 |
| MAKINDE, THEODORE JESUSEUN | 240591125 |

: Table C1: CSC 303 Group Members

# APPENDIX D: SAMPLE QUIZ QUESTIONS

The following table lists the eighteen practice questions defined in `QuestionBank.java`. Multiple-choice questions accept either the option number or the option text; true/false questions accept true/false aliases; fill-in-the-blank questions accept the listed answers after normalization.

| No. | Type | Category | Difficulty | Question | Options | Correct Answer |
|---|---|---|---|---|---|---|
| 1 | Multiple Choice | OOP | Easy | Which keyword is used by a class to implement an interface? | class; implements; extends; new | implements |
| 2 | True / False | OOP | Easy | A Java interface can contain private instance fields. | True; False | False |
| 3 | Fill in the Blank | OOP | Medium | The OOP principle that hides fields and exposes controlled access is __________. | — | encapsulation |
| 4 | Multiple Choice | Java Basics | Medium | Which keyword prevents a field from being reassigned after construction? | static; final; void; abstract | final |
| 5 | True / False | Java Basics | Easy | Java is a statically typed language. | True; False | True |
| 6 | Fill in the Blank | Java Basics | Easy | The entry point method of a Java application is __________. | — | main (main(), public static void main) |
| 7 | Multiple Choice | Collections | Easy | Which collection stores elements in insertion order and allows duplicates? | HashSet; ArrayList; TreeSet; Map | ArrayList |
| 8 | True / False | Collections | Medium | A HashMap allows duplicate keys. | True; False | False |
| 9 | Fill in the Blank | Collections | Medium | The Java class used to store questions in this project is __________. | — | ArrayList (array list) |
| 10 | True / False | OOP | Medium | A class can implement more than one interface. | True; False | True |
| 11 | Fill in the Blank | OOP | Medium | The interface method in this project that evaluates a student's response is __________. | — | checkAnswer (checkAnswer()) |
| 12 | Multiple Choice | OOP | Easy | Which access modifier makes a field visible only inside its own class? | public; protected; private; default | private |
| 13 | True / False | OOP | Hard | Polymorphism lets a Question variable refer to a MultipleChoiceQuestion object. | True; False | True |
| 14 | Fill in the Blank | OOP | Easy | The interface implemented by all question types in this project is __________. | — | Question |
| 15 | Multiple Choice | Collections | Easy | Which collection stores key-value pairs? | ArrayList; HashMap; LinkedList; Stack | HashMap |
| 16 | Fill in the Blank | Java Basics | Easy | The Java keyword used to create a new class instance is __________. | — | new |
| 17 | Multiple Choice | Java Basics | Medium | Which loop is best when the number of iterations is unknown? | for; while; switch; try | while |
| 18 | True / False | OOP | Hard | An abstract class can be instantiated directly. | True; False | False |

: Table D1: Sample Quiz Questions
