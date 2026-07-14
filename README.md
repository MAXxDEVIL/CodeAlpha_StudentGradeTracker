# CodeAlpha_StudentGradeTracker

A console-based Java application for inputting and managing student grades across multiple subjects. It calculates averages, highest, and lowest scores, and displays formatted summary reports.

## Features

- Add and remove students by name
- Add grades for any number of subjects per student
- View a quick list of all students with grade count and average
- View a detailed report per student showing all subjects, scores, average, highest, and lowest
- View a full class summary report with per-student stats, class average, and overall highest/lowest scores
- Input validation for empty names, duplicate students, and score range (0-100)

## Project Structure

| File              | Description                                                        |
| ----------------- | ------------------------------------------------------------------ |
| `Student.java`    | Data model — stores a student's name, subjects, and scores; computes average, highest, and lowest |
| `GradeTracker.java` | Manager — holds an `ArrayList<Student>` and provides add, find, remove, and summary report methods |
| `Main.java`       | Entry point — console menu-driven interface with all user interactions |

## How to Run

Compile all Java files, then run the Main class:

```bash
javac *.java
java Main
```

## Sample Output

```
========================================
    Student Grade Tracker
========================================
----------------------------------------
  1. Add a new student
  2. Add grade to a student
  3. View all students
  4. View detailed student report
  5. View class summary report
  6. Remove a student
  7. Exit
----------------------------------------
Enter your choice: 5

========================================================
               CLASS SUMMARY REPORT
========================================================
  Student              Average    Highest    Lowest     Subjects
  ------------------------------------------------------------
  cat_1                88.5       92.0       85.0       2
  cat_2                86.5       95.0       78.0       2
  cat_3                89.5       91.0       88.0       2
  ------------------------------------------------------------

  Total Students:      3
  Class Average:       88.2
  Highest Score:       95.0 (Bob)
  Lowest Score:        78.0 (Bob)
========================================================
```

## Technologies Used

- Java
- `ArrayList` for dynamic data storage
- `Scanner` for console input
- Formatted output via `printf` and `StringBuilder`
