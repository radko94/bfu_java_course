# hw02-methods

## Source

- document: `.resources/homework/javamethods(1).docx`
- theme: method-focused utility exercises
- package root: `edu.bfu.javacourse.hw02methods`

## Status

Implemented tasks `1`, `2`, `3`, `4`, `5`, `6`, `7`, `8`, and `10` from the source document.

## Build And Test

The root parent POM does not yet list this module, so run it directly by file path:

```bash
./mvnw -q -f homework/hw02-methods/pom.xml verify
./mvnw -q -f homework/hw02-methods/pom.xml package
```

## How To Run

```bash
java -jar homework/hw02-methods/target/hw02-methods.jar --help
```

The source wording says that values are entered by the user. This module maps them to command-line arguments so each task is easy to run, script, and test.

## Output And Validation Rules

- normal results are printed to standard output
- invalid input is printed to standard error
- success exits with code `0`
- validation or usage errors exit with code `2`
- unexpected runtime failures exit with code `1`

## Task Commands

### Task 02

Compute the Euclidean distance between two points.

```bash
java -jar homework/hw02-methods/target/hw02-methods.jar task02 0 0 3 4
# stdout: 5

java -jar homework/hw02-methods/target/hw02-methods.jar task02 -2.5 1.5 4.5 -0.5
# stdout: 7.280109889280518

java -jar homework/hw02-methods/target/hw02-methods.jar task02 abc 0 1 2
# stderr: Invalid x1 value 'abc'. Expected a decimal number.
# exit code: 2
```

### Task 03

Print employee information in the format required by the assignment.

```bash
java -jar homework/hw02-methods/target/hw02-methods.jar task03 Ivan Ivanov 34 Manager
# stdout:
# Name:
# Ivan Ivanov
# Age:
# 34
# Position:
# Manager

java -jar homework/hw02-methods/target/hw02-methods.jar task03 Ivan Ivanov -1 Manager
# stderr: Invalid age value '-1'. Expected a non-negative integer.
# exit code: 2
```

### Task 04

Calculate trip price as:

- `bed price * beds * days`
- plus `2 * ticket`

```bash
java -jar homework/hw02-methods/target/hw02-methods.jar task04 5 2 80
# stdout: 660

java -jar homework/hw02-methods/target/hw02-methods.jar task04 4 2 50.25
# stdout: 500.5

java -jar homework/hw02-methods/target/hw02-methods.jar task04 5 2 -1
# stderr: Invalid ticket value '-1'. Expected a non-negative decimal number.
# exit code: 2
```

### Task 05

Calculate food order price as:

- `pizza_price * pizza_amount`
- plus `drink_price * drinks_amount`
- plus a fixed delivery charge

```bash
java -jar homework/hw02-methods/target/hw02-methods.jar task05 8.5 2 2 3
# stdout: 28

java -jar homework/hw02-methods/target/hw02-methods.jar task05 0 0 0 0
# stdout: 5

java -jar homework/hw02-methods/target/hw02-methods.jar task05 8.5 2 2 -1
# stderr: Invalid drinks_amount value '-1'. Expected a non-negative integer.
# exit code: 2
```

### Task 06

Construct the quadratic equation whose roots are `p` and `q`.

```bash
java -jar homework/hw02-methods/target/hw02-methods.jar task06 3 4
# stdout: x^2 - 7x + 12 = 0

java -jar homework/hw02-methods/target/hw02-methods.jar task06 1 -1
# stdout: x^2 - 1 = 0

java -jar homework/hw02-methods/target/hw02-methods.jar task06 p 4
# stderr: Invalid p value 'p'. Expected a decimal number.
# exit code: 2
```

### Task 07

Check whether the provided values satisfy `c^2 = a^2 + b^2`.

```bash
java -jar homework/hw02-methods/target/hw02-methods.jar task07 3 4 5
# stdout: true

java -jar homework/hw02-methods/target/hw02-methods.jar task07 5 3 4
# stdout: false

java -jar homework/hw02-methods/target/hw02-methods.jar task07 a 4 5
# stderr: Invalid a value 'a'. Expected a decimal number.
# exit code: 2
```

### Task 08

Check whether two 10-element arrays have equal arithmetic means.

The CLI accepts each array as a single comma-separated argument.

```bash
java -jar homework/hw02-methods/target/hw02-methods.jar task08 \
  --arr1 1,2,3,4,5,6,7,8,9,10 \
  --arr2 10,9,8,7,6,5,4,3,2,1
# stdout: true

java -jar homework/hw02-methods/target/hw02-methods.jar task08 \
  --arr1 1,1,1,1,1,1,1,1,1,1 \
  --arr2 1,1,1,1,1,1,1,1,1,2
# stdout: false

java -jar homework/hw02-methods/target/hw02-methods.jar task08 \
  --arr1 1,2,3 \
  --arr2 1,2,3,4,5,6,7,8,9,10
# stderr: Invalid arr1 value '1,2,3'. Expected exactly 10 comma-separated numbers.
# exit code: 2
```

### Task 10

Recursively compute the `n`th element of the series `1, 1, 1, 3, 5, 9, 17, ...`.

```bash
java -jar homework/hw02-methods/target/hw02-methods.jar task10 1
# stdout: 1

java -jar homework/hw02-methods/target/hw02-methods.jar task10 7
# stdout: 17

java -jar homework/hw02-methods/target/hw02-methods.jar task10 0
# stderr: Invalid n value '0'. Expected a positive integer.
# exit code: 2
```

## Interpretation Notes

- Task `01`: the source explicitly says negative dimensions should return `-1`. The CLI keeps that behavior and prints `-1` to standard output instead of treating it as a CLI validation error.
- Task `03`: the homework asks for a printing method with no return value. This implementation keeps the exact output format but routes it through a formatter so it is easy to test and reuse from the CLI.
- Task `04`: the source text contradicts itself by both accepting a `ticket` argument and also saying ticket price is fixed inside the method. This implementation keeps the method signature from the assignment, treats `ticket` as the one-way ticket price supplied by the caller, and fixes only the single-bed price inside the method at `50.00`.
- Task `05`: the source leaves the delivery charge open. This implementation fixes it at `5.00`.
- Task `06`: the document text appears to contain a typo in the Vieta formula (`+pqx`). This implementation uses the standard quadratic form `x^2 - (p + q)x + pq = 0`.
- Task `07`: the assignment formula names the arguments as `a`, `b`, and `c` with `c^2 = a^2 + b^2`. This implementation therefore treats the third argument as the `c` position instead of reordering the values automatically.
- Task `08`: the document says the arrays have 10 elements and are passed into the method from outside the class. This implementation enforces exactly 10 elements for both arrays.
- Task `10`: the document does not define whether indexing starts at `0` or `1`. This implementation uses 1-based indexing, so the first, second, and third elements are all `1`.

## Testing Notes

- unit tests cover task logic, validation failures, malformed CLI input, standard output, standard error, and exit codes
- the module passes `verify` with JaCoCo line and branch coverage checks enabled for the implemented code, excluding only the tiny `Hw02MethodsMain` launcher wrapper
