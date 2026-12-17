**English** | [العربية](WALKTHROUGH.ar.md)

# Code Walkthrough — Java Fundamentals Exercises

One section per program.

1. [MatrixAddition](#1-matrixaddition)
2. [TopTwoStudents](#2-toptwostudents)
3. [MathPractice](#3-mathpractice)
4. [ShapesPolymorphism](#4-shapespolymorphism)
5. [ExceptionHandlingDemo](#5-exceptionhandlingdemo)

---

## 1. MatrixAddition
**Goal:** read two 2×2 matrices and print their sum.

### Reading the matrices
```java
int rows = 2, cols = 2;
int[][] matrix1 = new int[rows][cols];
int[][] matrix2 = new int[rows][cols];

for (int i = 0; i < rows; i++) {
    for (int j = 0; j < cols; j++) {
        System.out.print("Enter value for matrix1[" + i + "][" + j + "]: ");
        matrix1[i][j] = scanner.nextInt();
    }
}
```
- `int[][]` is a **2D array** — a table with rows and columns.
- **Nested loops**: the outer loop `i` picks the row, the inner loop `j` visits every column in that row.
- The prompt shows the exact cell, for example `matrix1[0][1]`.

### Adding them — `addMatrix`
```java
public static int[][] addMatrix(int[][] a, int[][] b) {
    int rows = a.length;
    int cols = a[0].length;
    int[][] result = new int[rows][cols];
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            result[i][j] = a[i][j] + b[i][j];
        }
    }
    return result;
}
```
- `a.length` = number of rows; `a[0].length` = number of columns in the first row. The method does not depend on the size 2, so it works for any matrix size.
- Each cell of the result is the sum of the matching cells.

### Printing — `printMatrix`
```java
for (int[] row : matrix) {
    for (int value : row) {
        System.out.print(value + " ");
    }
    System.out.println();
}
```
Enhanced for loops: the outer one takes each row (an `int[]`), the inner one each value in that row.

**Example:**
```
[1 2]   [5 6]   [ 6  8]
[3 4] + [7 8] = [10 12]
```

---

## 2. TopTwoStudents
**Goal:** read names and scores, then print the student with the highest score and the second highest.

```java
int score,
    highest = 0,
    secondHigest = 0;
String name = "",
    student1 = "",
    student2 = "";
```
- `highest` / `student1` → the top score and its owner
- `secondHigest` / `student2` → the second score and its owner

### The logic for each new student
```java
if (i == 0) {
    highest = score;
    student1 = name;
}
else if (i == 1 && score > highest) {
    secondHigest = highest;
    highest = score;
    student2 = student1;
    student1 = name;
}
else if (i == 1) {
    secondHigest = score;
    student2 = name;
}
else if (i > 1 && score > highest && score > secondHigest) {
    secondHigest = highest;
    student2 = student1;
    highest = score;
    student1 = name;
}
else if (i > 1 && score > secondHigest) {
    student2 = name;
    secondHigest = score;
}
```
| Case | What happens |
|---|---|
| First student | Becomes the top student |
| Second student, higher than first | Old top moves down to second; new student becomes top |
| Second student, not higher | Becomes second |
| Later student, new highest | Old top moves to second; new student becomes top |
| Later student, between the two | Replaces the second |
| Later student, lower than both | Nothing changes |

The important detail: when a new top score arrives, the old top is **moved down** to second place, not thrown away.

**Example:** A 80, B 95, C 70 → top: **B**, second: **A**.

---

## 3. MathPractice
**Goal:** the user picks an operation; the program applies it to two random numbers from 0 to 10.

```java
while (opChoice >= 1 || opChoice <= 5) {
    opChoice = S.nextInt();
    if (opChoice < 1 || opChoice > 5) {
        System.out.println("End of program!");
        break;
    }
    double num1 = R.nextInt(11);
    double num2 = R.nextInt(11);
```
- `R.nextInt(11)` gives a random whole number from 0 to 10.
- Any number outside 1–5 ends the program with **`break`**. The `while` condition is always true (every number is either ≥ 1 or ≤ 5), so `break` is the real exit.

### The operations
```java
switch (opChoice) {
    case 1: result = add(num1, num2);      ...
    case 2: result = subtract(num1, num2); ...
    case 3: result = multiply(num1, num2); ...
    case 4: result = divide(num1, num2);   ...
    case 5: result = power(num1, num2);    ...
}
```
Each operation is its own small method, which keeps `main` short.

```java
public static double subtract(double num1, double num2) {
    if (num1 < num2) {
        double temp = num1;
        num1 = num2;
        num2 = temp;
    }
    return num1 - num2;
}
```
`subtract` and `divide` **swap** the numbers so the larger one comes first. That way subtraction never gives a negative answer, and the printed line (which uses `Math.max` and `Math.min`) matches the calculation.

### Formatted output
```java
System.out.printf("Division: %.0f / %.0f = %.2f%n", Math.max(num1, num2), Math.min(num1, num2), result);
```
- `%.0f` prints a number with no decimals, `%.2f` with two decimals, `%n` starts a new line.

> Dividing by 0 with `double` does not crash in Java; it prints `Infinity` (or `NaN` for 0 / 0).

---

## 4. ShapesPolymorphism
**Goal:** show polymorphism — one method call, different behaviour.

```java
class Shape {
    void calculateArea() {
        System.out.println("Unknown shape");
    }
}

class Circle extends Shape {
    private double radius;
    ...
    @Override
    void calculateArea() {
        System.out.println("Circle area: " + (Math.PI * radius * radius));
    }
}
```
- `Shape` is the parent with a general `calculateArea`.
- `Circle` and `Rectangle` **override** it with their own formula: πr² and width × height.

```java
Shape[] shapes = new Shape[3];
shapes[0] = new Circle(5);
shapes[1] = new Rectangle(4, 6);
shapes[2] = new Rectangle(4, 7);

for (int i = 0; i < shapes.length; i++) {
    shapes[i].calculateArea();
}
```
- The array type is `Shape`, but it holds a `Circle` and two `Rectangle`s — a parent variable can hold a child object.
- The loop calls the same method each time, but Java runs the version of the **real object**:
```
Circle area: 78.53981633974483
Rectangle area: 24.0
Rectangle area: 28.0
```
This is **polymorphism**: adding a new shape (for example a triangle) needs no change to the loop.

---

## 5. ExceptionHandlingDemo
**Goal:** cause four common errors on purpose and handle each without crashing.

```java
try {
    int i = 10/0 ;
} catch (ArithmeticException e){
    System.out.println("Error 1");
} finally {
    System.out.println("تنفيذ هذا السطر دائما(1)");
}
```
- **`try`** — code that may fail
- **`catch`** — runs only if that type of error happens
- **`finally`** — **always** runs, error or not (the Arabic message means "this line always runs"). Used for clean-up, such as closing files.

| Block | Error caused | Exception caught |
|---|---|---|
| 1 | `10 / 0` | `ArithmeticException` |
| 2 | `y.length()` when `y` is `null` | `NullPointerException` |
| 3 | `x[4]` in an array of 3 | `ArrayIndexOutOfBoundsException` |
| 4 | Age is −5 | `IllegalArgumentException` (thrown on purpose) |

### Throwing your own exception
```java
int age = -5;
if (age < 0) {
    throw new IllegalArgumentException("العمر لا يمكن أن يكون أقل من صفر");
}
```
Java has no rule against negative ages, so the program **throws** an exception itself with the message "Age cannot be less than zero". `e.getMessage()` in the `catch` block prints that message.
