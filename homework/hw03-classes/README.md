# hw03-classes

## Source

- document: `.resources/homework/javaclasses(1).docx`
- theme: basic class modeling
- package root: `edu.bfu.javacourse.hw03classes`

## Implemented Scope

- implemented tasks from the source document: `1` through `8`
- implemented models:
  - `task01.Rational`
  - `task02.CoordinatePoint`
  - `task03.Student`
  - `task04.Triangle`
  - `task05.HomeworkTime`
  - `task06.HomeworkDateBatch`
  - `task07.HomeworkDate`
  - `task07.Receipt`
  - `task08.Laptop`

## Build And Test

```bash
./mvnw -q -f homework/hw03-classes/pom.xml verify
./mvnw -q -f homework/hw03-classes/pom.xml package
```

## How To Run

The module is packaged as an executable jar:

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar --help
```

The source wording says the values are entered by the user. This module maps those values to command-line arguments so the tasks remain deterministic and fully testable.

## Output And Validation Rules

- normal results are printed to standard output
- invalid input is printed to standard error
- success exits with code `0`
- validation or usage errors exit with code `2`
- task `2` prints only the Euclidean distance
- task `4` computes `alpha`, `beta`, and `gamma` from the three valid sides by the law of cosines because the source defines those fields but only asks the user to enter side lengths
- task `5` prints time as `HH:mm:ss.SSS`
- tasks `6` and `7` use a module-local `HomeworkDate` type to avoid collisions with `java.util.Date`
- tasks `6` and `7` validate `dayOfMonth` against the calendar month and year, validate `dayOfWeek` only as a numeric range from `1` to `7`, and do not infer or cross-check the real weekday because the source text does not require that behavior
- task `8` compares laptops by RAM first and CPU clock second; equal RAM and equal CPU clock produce `better=equal`

## Task Commands

### Task 01

Create two rational numbers, then print their sum and difference.

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task01 1 3 2 5
# stdout:
# sum=11/15
# difference=-1/15
```

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task01 1 0 2 5
# stderr: Invalid denominator value '0'. Expected a non-zero integer.
# exit code: 2
```

### Task 03

Provide four students as four groups of `firstName lastName grade gender`, then print all entered values.

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task03 \
  Ivan Ivanov 5.50 male \
  Maria Petrova 6 female \
  Georgi Dimitrov 4.25 male \
  Elena Stoyanova 5 female
# stdout:
# Student[firstName=Ivan, lastName=Ivanov, grade=5.5, gender=male]
# Student[firstName=Maria, lastName=Petrova, grade=6, gender=female]
# Student[firstName=Georgi, lastName=Dimitrov, grade=4.25, gender=male]
# Student[firstName=Elena, lastName=Stoyanova, grade=5, gender=female]
```

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task03 \
  Ivan Ivanov 5 male \
  Maria Petrova oops female \
  Georgi Dimitrov 4 male \
  Elena Stoyanova 5 female
# stderr: Invalid grade value 'oops'. Expected a decimal number.
# exit code: 2
```

### Task 02

Create two points and print the Euclidean distance between them.

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task02 0 0 3 4
# stdout: distance=5
```

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task02 1 bad 2 3
# stderr: Invalid y1 value 'bad'. Expected a decimal number.
# exit code: 2
```

### Task 04

Create and print a triangle only when the three entered sides are valid.

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task04 3 4 5
# stdout: Triangle[a=3, b=4, c=5, alpha=36.86989764584401, beta=53.13010235415599, gamma=90]
```

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task04 1 2 3
# stderr: Invalid triangle sides '1, 2, 3'. Expected three positive lengths that satisfy the triangle inequality.
# exit code: 2
```

### Task 05

Create and print one validated time object.

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task05 9 7 5 3
# stdout: 09:07:05.003
```

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task05 24 0 0 0
# stderr: Invalid hour value '24'. Expected an integer from 0 to 23.
# exit code: 2
```

### Task 06

Provide five dates as five groups of `dayOfMonth month dayOfWeek year`, then print all valid values.

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task06 \
  1 1 1 2025 \
  2 1 2 2025 \
  3 1 3 2025 \
  4 1 4 2025 \
  5 1 5 2025
# stdout:
# 2025-01-01 (dayOfWeek=1)
# 2025-01-02 (dayOfWeek=2)
# 2025-01-03 (dayOfWeek=3)
# 2025-01-04 (dayOfWeek=4)
# 2025-01-05 (dayOfWeek=5)
```

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task06 \
  1 1 1 2025 \
  2 1 2 2025 \
  31 2 3 2025 \
  4 1 4 2025 \
  5 1 5 2025
# stderr: Invalid dayOfMonth value '31'. Expected a valid calendar day for month 2 and year 2025.
# exit code: 2
```

### Task 07

Create and print one receipt using a composed date object.

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task07 29 2 4 2024 123.45 24.69
# stdout: Receipt[date=2024-02-29 (dayOfWeek=4), amount=123.45, tax=24.69]
```

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task07 31 2 3 2025 12 -1
# stderr: Invalid dayOfMonth value '31'. Expected a valid calendar day for month 2 and year 2025.
# exit code: 2
```

### Task 08

Create two laptops, print them, and report which one is better.

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task08 \
  16 2.8 Ryzen7 RTX4060 \
  8 3.6 CoreI7 RTX4050
# stdout:
# Laptop[ram=16GB, cpuClock=2.8GHz, cpuModel=Ryzen7, gpuModel=RTX4060]
# Laptop[ram=8GB, cpuClock=3.6GHz, cpuModel=CoreI7, gpuModel=RTX4050]
# better=first
```

```bash
java -jar homework/hw03-classes/target/hw03-classes.jar task08 \
  16 0 CPU GPU \
  8 3 CPU2 GPU2
# stderr: Invalid cpuClock value '0'. Expected a decimal number greater than 0.
# exit code: 2
```

## Testing Notes

- unit tests cover all model behavior and validation rules for tasks `1` through `8`
- CLI tests cover success cases, usage errors, validation errors, stdout, stderr, and exit codes
- JaCoCo is configured to require 100% line and branch coverage for this module, excluding only the tiny `Hw03ClassesMain` launcher wrapper
