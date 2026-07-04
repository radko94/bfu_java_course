# hw01-arrays

## Source

- document: `.resources/homework/javaarrays(1).docx`
- theme: primitive arrays and basic algorithms
- package root: `edu.bfu.javacourse.hw01arrays`

## Status

This module implements tasks `1` through `10` from the source document.

## Build And Test

```bash
./mvnw -q -f homework/hw01-arrays/pom.xml verify
./mvnw -q -f homework/hw01-arrays/pom.xml package
```

## How To Run

The module is packaged as an executable jar:

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar --help
```

The source document says the user enters array elements interactively. This module maps that input to comma-separated command-line arguments so the tasks stay easy to run, script, and test.

## Output And Validation Rules

- normal results are printed to standard output
- invalid input is printed to standard error
- success exits with code `0`
- validation or usage errors exit with code `2`
- tasks `02`, `04`, and `06` print labeled multi-line output so the distinct results remain unambiguous
- task `05` prints one line per distinct value in first-encounter order
- tasks `07` and `10` require exactly `10` integers where the original wording fixes the array length

## Task Commands

### Task 01

Print the entered elements in reverse order.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task01 "3,1,2"
# stdout: 2,1,3

java -jar homework/hw01-arrays/target/hw01-arrays.jar task01 "1,,2"
# stderr: Invalid elements value '1,,2'. Element 2 is blank. Use comma-separated integers.
# exit code: 2
```

### Task 02

Print the sum, product, and arithmetic mean of the entered elements.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task02 "2,3,4"
# stdout:
# sum=9
# product=24
# average=3.0

java -jar homework/hw01-arrays/target/hw01-arrays.jar task02 "1,two,3"
# stderr: Invalid elements value '1,two,3'. Element 2 ('two') is not a valid integer. Use comma-separated integers.
# exit code: 2
```

### Task 03

Transfer only the positive even elements into a second array and print it.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task03 "3,4,-2,8,0,5"
# stdout: 4,8

java -jar homework/hw01-arrays/target/hw01-arrays.jar task03 "-3,-2,0,7"
# stdout:
```

### Task 04

Transfer multiples of `3` and multiples of `5` into separate arrays and print both arrays.

Interpretation used here: the source wording says to print the second and third arrays but does not define a concrete layout, so the module prints labeled lines `multiplesOf3=...` and `multiplesOf5=...`.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task04 "3,5,6,10,15,7"
# stdout:
# multiplesOf3=3,6,15
# multiplesOf5=5,10,15

java -jar homework/hw01-arrays/target/hw01-arrays.jar task04 ""
# stderr: Invalid elements value ''. Expected a comma-separated list of integers. Provide at least one element.
# exit code: 2
```

### Task 05

Count how many times each element occurs in the array.

Interpretation used here: the source wording does not define an exact print format, so the module prints each distinct value once in encounter order as `value -> count`.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task05 "4,4,1,4,1"
# stdout:
# 4 -> 3
# 1 -> 2

java -jar homework/hw01-arrays/target/hw01-arrays.jar task05 "1,two,3"
# stderr: Invalid elements value '1,two,3'. Element 2 ('two') is not a valid integer. Use comma-separated integers.
# exit code: 2
```

### Task 06

Print the smallest and largest array element.

Interpretation used here: the source wording asks for both values without fixing an output format, so the module prints labeled lines `min=...` and `max=...`.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task06 "8,-4,15,0,3"
# stdout:
# min=-4
# max=15

java -jar homework/hw01-arrays/target/hw01-arrays.jar task06 ""
# stderr: Invalid elements value ''. Expected a comma-separated list of integers. Provide at least one element.
# exit code: 2
```

### Task 07

Read two arrays with `10` elements each, build an array from the sums of the elements at the same positions, and print it.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task07 "1,2,3,4,5,6,7,8,9,10" "10,9,8,7,6,5,4,3,2,1"
# stdout: 11,11,11,11,11,11,11,11,11,11

java -jar homework/hw01-arrays/target/hw01-arrays.jar task07 "1,2,3" "4,5,6"
# stderr: Invalid first array value '1,2,3'. Expected exactly 10 integers. Provide exactly 10 comma-separated integers.
# exit code: 2
```

### Task 08

Count how many prime numbers are present in the array.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task08 "2,3,4,5,17"
# stdout: 4

java -jar homework/hw01-arrays/target/hw01-arrays.jar task08 ""
# stderr: Invalid elements value ''. Expected a comma-separated list of integers. Provide at least one element.
# exit code: 2
```

### Task 09

Replace every even number in the array with `0` and print the result.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task09 "1,2,3,4,5"
# stdout: 1,0,3,0,5

java -jar homework/hw01-arrays/target/hw01-arrays.jar task09 ""
# stderr: Invalid elements value ''. Expected a comma-separated list of integers. Provide at least one element.
# exit code: 2
```

### Task 10

Read `10` elements into an array, build a `5`-element array from the sums of neighboring pairs, and print the result.

```bash
java -jar homework/hw01-arrays/target/hw01-arrays.jar task10 "1,2,3,4,5,6,7,8,9,10"
# stdout: 3,7,11,15,19

java -jar homework/hw01-arrays/target/hw01-arrays.jar task10 "1,2,3,4"
# stderr: Invalid elements value '1,2,3,4'. Expected exactly 10 integers. Provide exactly 10 comma-separated integers.
# exit code: 2
```

## Testing Notes

- the tests cover reusable array logic, parsing helpers, formatting helpers, CLI output, validation messages, standard error handling, and exit codes
- the module passes JaCoCo line and branch coverage checks during `verify`, excluding only the tiny `Hw01ArraysMain` launcher wrapper
