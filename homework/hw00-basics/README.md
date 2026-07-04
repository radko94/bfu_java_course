# hw00-basics

## Source

- document: `.resources/homework/Задачи за упражнение(2).docx`
- theme: expressions, conditions, loops, console output
- package root: `edu.bfu.javacourse.hw00basics`

## Status

Implemented tasks `1` through `16` from the source document.

## Build And Test

```bash
./mvnw -q -pl homework/hw00-basics verify
./mvnw -q -pl homework/hw00-basics package
```

## How To Run

The module is packaged as an executable jar:

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar --help
```

The source wording says that some values are “entered by the user”. This implementation maps those values to command-line arguments rather than interactive stdin so the tasks are easier to run, script, and test.

## Output And Validation Rules

- normal results are printed to standard output
- invalid input is printed to standard error
- success exits with code `0`
- validation or usage errors exit with code `2`
- tasks `14` and `15` print comma-separated values without spaces
- task `16` defaults to symbol `o` and also supports `--symbol`
- task `16` uses the interpretation that the last row has width equal to the requested row count

## Task Commands

### Tasks 01-09

These tasks have no runtime input and simply print the evaluated result.

| Task | Command | Output |
| --- | --- | --- |
| 01 | `java -jar homework/hw00-basics/target/hw00-basics.jar task01` | `27.920827186959386` |
| 02 | `java -jar homework/hw00-basics/target/hw00-basics.jar task02` | `23.614487239975006` |
| 03 | `java -jar homework/hw00-basics/target/hw00-basics.jar task03` | `-0.08507354456675305` |
| 04 | `java -jar homework/hw00-basics/target/hw00-basics.jar task04` | `0.0003496618511117351` |
| 05 | `java -jar homework/hw00-basics/target/hw00-basics.jar task05` | `0.16666666666666669` |
| 06 | `java -jar homework/hw00-basics/target/hw00-basics.jar task06` | `false` |
| 07 | `java -jar homework/hw00-basics/target/hw00-basics.jar task07` | `false` |
| 08 | `java -jar homework/hw00-basics/target/hw00-basics.jar task08` | `true` |
| 09 | `java -jar homework/hw00-basics/target/hw00-basics.jar task09` | `false` |

### Task 10

Print the number of days in a month.

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar task10 2
# stdout: 28

java -jar homework/hw00-basics/target/hw00-basics.jar task10 11
# stdout: 30

java -jar homework/hw00-basics/target/hw00-basics.jar task10 13
# stderr: Invalid month value '13'. Expected an integer from 1 to 12.
# exit code: 2
```

### Task 11

Compute the sum of `sum((i^2 - 1) / (i^2 + 1))` for `i = 1..n`.

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar task11 1
# stdout: 0

java -jar homework/hw00-basics/target/hw00-basics.jar task11 5
# stdout: 3.205429864253394

java -jar homework/hw00-basics/target/hw00-basics.jar task11 abc
# stderr: Invalid n value 'abc'. Expected an integer.
# exit code: 2
```

### Task 12

Compute the product of `product((i - 1) / (i + 1))` for `i = 1..n`.

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar task12 1
# stdout: 0

java -jar homework/hw00-basics/target/hw00-basics.jar task12 5
# stdout: 0
```

### Task 13

Count integers divisible by `7` in the inclusive interval from `-1` down to the provided negative integer.

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar task13 -7
# stdout: 1

java -jar homework/hw00-basics/target/hw00-basics.jar task13 -15
# stdout: 2

java -jar homework/hw00-basics/target/hw00-basics.jar task13 0
# stderr: Invalid end value '0'. Expected a negative integer.
# exit code: 2
```

### Task 14

Print all positive integers whose square is smaller than the provided positive integer.

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar task14 2
# stdout: 1

java -jar homework/hw00-basics/target/hw00-basics.jar task14 26
# stdout: 1,2,3,4,5

java -jar homework/hw00-basics/target/hw00-basics.jar task14 0
# stderr: Invalid limit value '0'. Expected a positive integer.
# exit code: 2
```

### Task 15

Print all positive integers that participate in a consecutive pair whose sum is less than or equal to `n`.

This follows the source example from `.resources/homework/Задачи за упражнение(2).docx`, where input `17` yields `1,2,3,4,5,6,7,8,9`. The implementation therefore prints every number that belongs to at least one valid pair, not only the pair-starting values.

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar task15 3
# stdout: 1,2

java -jar homework/hw00-basics/target/hw00-basics.jar task15 17
# stdout: 1,2,3,4,5,6,7,8,9

java -jar homework/hw00-basics/target/hw00-basics.jar task15 -1
# stderr: Invalid limit value '-1'. Expected a positive integer.
# exit code: 2
```

### Task 16

Draw a hollow triangle with the given row count.

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar task16 1
# stdout:
# o
```

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar task16 --symbol '*' 4
# stdout:
# *
# * *
# *  *
# ****
```

```bash
java -jar homework/hw00-basics/target/hw00-basics.jar task16 --symbol ab 4
# stderr: Invalid symbol value 'ab'. Expected a single non-whitespace character.
# exit code: 2
```

## Testing Notes

- the tests cover successful calculations, validation failures, malformed CLI input, standard output, standard error, and CLI exit codes
- the module runs with 100% line and branch coverage under JaCoCo, excluding only the tiny `Hw00BasicsMain` launcher wrapper that delegates to `System.exit`
