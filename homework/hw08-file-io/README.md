# hw08-file-io

## Source

- document: `.resources/homework/javafile(1).docx`
- theme: file I/O and serialization
- package root: `edu.bfu.javacourse.hw08fileio`

## Status

Implemented tasks `1` through `3`.

## Build And Test

```bash
./mvnw -q -pl homework/hw08-file-io verify
./mvnw -q -pl homework/hw08-file-io package
```

## How To Run

```bash
java -jar homework/hw08-file-io/target/hw08-file-io.jar --help
```

## Notes And Interpretations

- task `1` stores one plaintext password file per username
- task `2` keeps a module-local serialized `User` model rather than reusing another module's class
- task `2` uses an allow-list object input filter so only expected serialized classes are read back
- task `3` serializes module-local archive objects representing earlier exercise types: student, point, and time

## Task Commands

### Task 01

```bash
java -jar homework/hw08-file-io/target/hw08-file-io.jar task01-register --store-dir target/hw08-users/plain --username ivan --password pass123
# stdout: Registration successful.

java -jar homework/hw08-file-io/target/hw08-file-io.jar task01-login --store-dir target/hw08-users/plain --username ivan --password pass123
# stdout: Login successful.

java -jar homework/hw08-file-io/target/hw08-file-io.jar task01-login --store-dir target/hw08-users/plain --username ivan --password wrong
# stderr: Incorrect password for user 'ivan'. Re-enter the password and try again.
# exit code: 2
```

### Task 02

```bash
java -jar homework/hw08-file-io/target/hw08-file-io.jar task02-register --store-dir target/hw08-users/serialized --nickname ivan --password pass123
# stdout: Serialized registration successful.

java -jar homework/hw08-file-io/target/hw08-file-io.jar task02-login --store-dir target/hw08-users/serialized --nickname ivan --password pass123
# stdout: Serialized login successful.

java -jar homework/hw08-file-io/target/hw08-file-io.jar task02-register --store-dir target/hw08-users/serialized --nickname "bad/name" --password pass123
# stderr: Invalid nickname value 'bad/name'. Use only letters, digits, dot, underscore, or hyphen.
# exit code: 2
```

### Task 03

```bash
java -jar homework/hw08-file-io/target/hw08-file-io.jar task03-write-student --output target/hw08-archive/student.ser --name "Maria Petrova" --age 20 --grade 5.75 --gender female
# stdout: Archived student written to target/hw08-archive/student.ser.

java -jar homework/hw08-file-io/target/hw08-file-io.jar task03-read target/hw08-archive/student.ser
# stdout: Student{name='Maria Petrova', age=20, grade=5.75, gender='female'}

java -jar homework/hw08-file-io/target/hw08-file-io.jar task03-write-time --output target/hw08-archive/time.ser --hour 25 --minute 0 --second 0 --millisecond 0
# stderr: Invalid hour value '25'. Expected an integer from 0 to 23.
# exit code: 2
```

## Testing Notes

- file and serialization tests use temporary directories and round-trip assertions
- negative-path tests cover duplicate registration, missing files, invalid credentials, invalid nicknames, disallowed serialized types, and malformed archived data
