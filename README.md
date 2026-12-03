# super-fortnight

Java code examples for **COMP 1103 Software Development** (Diploma in IT, LSBF).

## Requirements
- JDK 21 (any current LTS works)
- IntelliJ IDEA, VS Code with the Java extension pack, or just a terminal

Check your setup:

```
java -version
javac -version
```

## Layout
| Location | What is in it |
|---|---|
| Top-level `*.java` files | Original examples from earlier terms (one class per file, default package) |
| `people/`, `shape/` | Package examples for the inheritance and interface lessons |
| `lessons-2026/lessonNN/` | New examples matching the 2026 slides, one folder per lesson |

## Compile and run
Single file in the default package:

```
javac Grade.java
java Grade
```

Everything in a folder:

```
cd lessons-2026/lesson06
javac *.java
java BankAccountDemo
```

Packages (run from the folder that contains `sg/`):

```
cd lessons-2026/lesson07
javac sg/lsbf/bank/Money.java sg/lsbf/app/MoneyDemo.java
java sg.lsbf.app.MoneyDemo
```

Compiled `.class` files are ignored by git (see `.gitignore`).

## Note
Prices, grade bands and interest rates in the examples are made up for teaching.
