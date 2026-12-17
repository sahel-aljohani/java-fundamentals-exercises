**English** | [العربية](README.ar.md)

# Java Fundamentals Exercises

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)

A collection of short programs from my first Java courses. Each file runs on its own.

| File | What it does | Concepts |
|---|---|---|
| `MatrixAddition.java` | Reads two 2×2 matrices and prints their sum | 2D arrays, nested loops, methods |
| `TopTwoStudents.java` | Reads student names and scores and finds the top two | Loops, conditions, tracking max values |
| `MathPractice.java` | Applies the chosen operation to two random numbers | `switch`, `Random`, methods, `printf` |
| `ShapesPolymorphism.java` | Calculates the area of circles and rectangles | Inheritance, polymorphism, overriding |
| `ExceptionHandlingDemo.java` | Catches common runtime errors | `try/catch/finally`, `throw` |

## Project structure
```
java-fundamentals-exercises/
├── src/
│   ├── MatrixAddition.java
│   ├── TopTwoStudents.java
│   ├── MathPractice.java
│   ├── ShapesPolymorphism.java
│   └── ExceptionHandlingDemo.java
└── docs/
    ├── WALKTHROUGH.md
    └── WALKTHROUGH.ar.md
```

## How to run
```bash
javac src/*.java
java -cp src MatrixAddition
```
Replace `MatrixAddition` with the name of any other file.

## Code explanation
Each program is explained step by step in **[docs/WALKTHROUGH.md](docs/WALKTHROUGH.md)**.

---
*University coursework — Information Systems, Taibah University.*
