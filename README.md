# Java OOP Practice

Practice programs from my first-year Object Oriented Programming module (SE1020) at SLIIT.
Each lab focuses on one part of OOP in Java, and every exercise sits in its own folder so the
class names don't clash and each one can be compiled and run on its own.

## What's inside

| Lab | Topic | Exercises |
|-----|-------|-----------|
| 01 | Variables, arrays, loops, simple classes | marathon distance, array sum, even/odd checker, star patterns, calculator |
| 02 | User input, arrays and strings | overtime salary, array stats, text analyzer, seconds converter, word array |
| 03 | Encapsulation (private fields, getters/setters, validation) | savings account, product stock, employee bonus |
| 04 | Constructor and method overloading | book catalogue, shopping discounts, driver bonus |
| 05 | Overloading and a small ordering system | pizza order |
| 06 | Inheritance and method overriding | course fees, memberships, shapes, vehicles |
| 07 | Polymorphism | hotel booking, meal orders |
| 08 | Class relationships (association, bidirectional association, dependency) | student and course, library and books, printer and document |
| 09 | Abstract classes, interfaces, static members | transport fares, printable items, static university name, device inventory, payroll, e-learning |

Lab 05 also had noun-verb analysis questions, which are design work rather than code, so only the pizza
order exercise is here.

## How to run an exercise

You need a JDK (Java 8 or newer). From the repo root, for example:

```bash
cd lab06-inheritance/q1-course-fees
javac *.java
java CourseApp
```

The class that contains `main` is the one ending in `App` (or `Main` / `Demo` / the program name
for the single-file exercises in labs 01 and 02).

## Notes

- Written while learning, so the focus is on showing each concept clearly rather than on
  production-level error handling.
- Some programs read from the console with `Scanner`, so just type the values when prompted.
