# hw04-constructors

## Source

- document: `.resources/homework/javaconstr(1).docx`
- theme: constructors, copy constructors, getters, and setters
- package root: `edu.bfu.javacourse.hw04constructors`

## Status

Implemented tasks `1` through `11` from the source document.

## Build And Test

```bash
./mvnw -q -f homework/hw04-constructors/pom.xml verify
./mvnw -q -f homework/hw04-constructors/pom.xml package
```

## How To Run

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar --help
```

The source wording says the values are entered by the user. This module maps that input to command-line arguments so every task remains runnable and testable without interactive stdin.

## Output And Validation Rules

- normal results are printed to standard output
- invalid input is printed to standard error
- success exits with code `0`
- validation or usage errors exit with code `2`
- task `03` expects four consecutive student records, each as `firstName lastName grade gender`
- accepted gender values are `MALE`, `FEMALE`, and `OTHER` (case-insensitive)

## Interpretation Notes

- task `03`: `grade` is treated as a Bulgarian school grade and is validated in the range `2.0` to `6.0`
- task `04`: “use Math for calculations” is implemented as perimeter and Heron-formula area output
- task `06`: `dayOfWeek` is treated as an independent numeric field from `1` to `7`, while `dayOfMonth`, `month`, and `year` must still form a real calendar date
- task `07`: the receipt task uses its own package-local `Date` class with only `day`, `month`, and `year`, matching the source wording for that exercise

## Task Commands

### Task 01

Add and subtract two rational numbers.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task01 1 2 1 3
# stdout:
# sum=5/6
# difference=1/6

java -jar homework/hw04-constructors/target/hw04-constructors.jar task01 1 0 1 3
# stderr: Invalid denominator value '0'. Expected a non-zero integer.
# exit code: 2
```

### Task 02

Compute the distance between two points.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task02 0 0 3 4
# stdout: 5.0

java -jar homework/hw04-constructors/target/hw04-constructors.jar task02 abc 0 3 4
# stderr: Invalid x1 value 'abc'. Expected a decimal number.
# exit code: 2
```

### Task 03

Print four students.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task03 \
  Ana Ivanova 5.5 FEMALE \
  Boris Petrov 4.0 MALE \
  Chris Dimitrov 6.0 OTHER \
  Dani Georgieva 5.0 FEMALE
# stdout:
# Student[firstName=Ana, lastName=Ivanova, grade=5.5, gender=FEMALE]
# Student[firstName=Boris, lastName=Petrov, grade=4.0, gender=MALE]
# Student[firstName=Chris, lastName=Dimitrov, grade=6.0, gender=OTHER]
# Student[firstName=Dani, lastName=Georgieva, grade=5.0, gender=FEMALE]

java -jar homework/hw04-constructors/target/hw04-constructors.jar task03 \
  Ana Ivanova 1.0 FEMALE \
  Boris Petrov 4.0 MALE \
  Chris Dimitrov 6.0 OTHER \
  Dani Georgieva 5.0 FEMALE
# stderr: Invalid grade value '1.0'. Expected a finite grade from 2.0 to 6.0.
# exit code: 2
```

### Task 04

Validate triangle sides and print the stored values, perimeter, and area.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task04 3 4 5
# stdout: Triangle[a=3.0, b=4.0, c=5.0, perimeter=12.0, area=6.0]

java -jar homework/hw04-constructors/target/hw04-constructors.jar task04 1 2 3
# stderr: Invalid triangle sides [1.0, 2.0, 3.0]. Expected positive sides that satisfy the triangle inequality.
# exit code: 2
```

### Task 05

Validate and print a time value.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task05 9 5 7 45
# stdout: 09:05:07.045

java -jar homework/hw04-constructors/target/hw04-constructors.jar task05 24 0 0 0
# stderr: Invalid hour value '24'. Expected an integer from 0 to 23.
# exit code: 2
```

### Task 06

Validate and print a date with weekday text.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task06 29 2 4 2024
# stdout: 29.02.2024 (Thursday)

java -jar homework/hw04-constructors/target/hw04-constructors.jar task06 31 2 1 2024
# stderr: Invalid date values dayOfMonth='31', month='2', year='2024'. Expected a real calendar date.
# exit code: 2
```

### Task 07

Create and print a receipt.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task07 15 3 2024 12.50 2.50
# stdout: Receipt[date=15.03.2024, amount=12.5, tax=2.5]

java -jar homework/hw04-constructors/target/hw04-constructors.jar task07 31 2 2024 12.50 2.50
# stderr: Invalid date values day='31', month='2', year='2024'. Expected a real calendar date.
# exit code: 2
```

### Task 08

Compare two laptops, prioritizing RAM over CPU clock.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task08 \
  32 2.1 CPU1 GPU1 \
  16 4.5 CPU2 GPU2
# stdout: Laptop 1 is better.

java -jar homework/hw04-constructors/target/hw04-constructors.jar task08 \
  16 3.2 CPU1 GPU1 \
  16 3.2 CPU2 GPU2
# stdout: The laptops are equivalent.

java -jar homework/hw04-constructors/target/hw04-constructors.jar task08 \
  0 3.2 CPU1 GPU1 \
  16 3.2 CPU2 GPU2
# stderr: Invalid ram value '0'. Expected a positive integer.
# exit code: 2
```

### Task 09

Create and print a delivery.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task09 2.5 14.99 true
# stdout: Delivery[packageWeight=2.5, packagePrice=14.99, isUrgent=true]

java -jar homework/hw04-constructors/target/hw04-constructors.jar task09 2.5 14.99 maybe
# stderr: Invalid isUrgent value 'maybe'. Expected true or false.
# exit code: 2
```

### Task 10

Create and print a ship.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task10 Cargo 25000 180.5 Containers Oceanic
# stdout: Ship[type=Cargo, weight=25000.0, length=180.5, cargoType=Containers, companyName=Oceanic]

java -jar homework/hw04-constructors/target/hw04-constructors.jar task10 Cargo 0 180.5 Containers Oceanic
# stderr: Invalid weight value '0.0'. Expected a positive finite decimal number.
# exit code: 2
```

### Task 11

Create and print a user.

```bash
java -jar homework/hw04-constructors/target/hw04-constructors.jar task11 alex secret 2026-07-02 male
# stdout: User[userName=alex, password=secret, registrationDate=2026-07-02, gender=MALE]

java -jar homework/hw04-constructors/target/hw04-constructors.jar task11 alex secret 2026-07-02 robot
# stderr: Invalid gender value 'robot'. Expected one of: MALE, FEMALE, OTHER.
# exit code: 2
```

## Testing Notes

- constructor, copy-constructor, getter, setter, arithmetic, formatting, and validation behavior are tested explicitly for the constructor-heavy tasks
- CLI tests cover standard output, standard error, and exit codes separately
- the module passes `./mvnw -q -f homework/hw04-constructors/pom.xml verify` with JaCoCo line and branch coverage checks enabled
