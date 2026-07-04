# hw05-arraylist

## Source

- document: `.resources/homework/ArraList(1).docx`
- theme: `ArrayList` and simple searchable object collections
- package root: `edu.bfu.javacourse.hw05arraylist`

## Status

Implemented tasks `1` through `6`.

## Build And Test

```bash
./mvnw -q -pl homework/hw05-arraylist verify
./mvnw -q -pl homework/hw05-arraylist package
```

## How To Run

```bash
java -jar homework/hw05-arraylist/target/hw05-arraylist.jar --help
```

This module maps the source's interactive list/file input to CLI arguments and CSV sample files so the behavior is easy to rerun and test.

## Notes And Interpretations

- task `1` splits around the first pivot occurrence only
- task `1` fails if the pivot is missing from the list
- task `5` searches by exact case-sensitive name and prints every matching student
- tasks `5` and `6` use semicolon-separated CSV files with exactly `10` rows, matching the assignment wording

## Sample Data

- students: [samples/students.csv](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw05-arraylist/samples/students.csv:1)
- books: [samples/books.csv](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw05-arraylist/samples/books.csv:1)

## Task Commands

### Task 01

```bash
java -jar homework/hw05-arraylist/target/hw05-arraylist.jar task01 --list "{1,4,7,6,5,2,1,3}" --pivot 7
# stdout:
# {1,4}
# {6,5,2,1,3}

java -jar homework/hw05-arraylist/target/hw05-arraylist.jar task01 --list "1,2,3" --pivot 7
# stderr: Pivot value '7' was not found in the list. Provide a pivot that exists in the input list.
# exit code: 2
```

### Task 02

```bash
java -jar homework/hw05-arraylist/target/hw05-arraylist.jar task02 4
# stdout: {-2,0,0,-2,-6}
```

### Task 03

```bash
java -jar homework/hw05-arraylist/target/hw05-arraylist.jar task03 4
# stdout: {1,2,4,8,16}
```

### Task 04

```bash
java -jar homework/hw05-arraylist/target/hw05-arraylist.jar task04 --list "{1,3,2,4}" --value 2
# stdout: {2,1,2,3,2,2,2,4}
```

### Task 05

```bash
java -jar homework/hw05-arraylist/target/hw05-arraylist.jar task05 --students homework/hw05-arraylist/samples/students.csv --name "Maria Petrova"
# stdout:
# Student{name='Maria Petrova', age=20, grade=5.75, gender='female'}
# Student{name='Maria Petrova', age=23, grade=4.8, gender='female'}

java -jar homework/hw05-arraylist/target/hw05-arraylist.jar task05 --students homework/hw05-arraylist/samples/students.csv --name Unknown
# stdout: No students found with name 'Unknown'.
```

### Task 06

```bash
java -jar homework/hw05-arraylist/target/hw05-arraylist.jar task06 --books homework/hw05-arraylist/samples/books.csv
# stdout: prints all 10 books, one per line

java -jar homework/hw05-arraylist/target/hw05-arraylist.jar task06 --books missing.csv
# stderr: Books file 'missing.csv' was not found. Provide an existing CSV file.
# exit code: 2
```

## Testing Notes

- the module enforces full JaCoCo line and branch coverage, excluding only the tiny `Hw05ArrayListMain` launcher wrapper
- tests cover successful behavior, malformed input, missing files, output formatting, standard streams, and exit codes
