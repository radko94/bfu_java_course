# Virtual Library Course Project

This module implements the BFU virtual-library assignment from
`.resources/course-project/javaprojectlibrary(1).docx`.

## Status

Implemented. The Maven build runs unit, persistence, and console-flow tests and
enforces at least 80% line coverage and 70% branch coverage, excluding the
minimal `main` launcher.

## Application Model

The brief is implemented as a Java 21 console application. The source document
describes menus, entered values, and printed results, and does not require a
graphical interface.

The application supports:

- user registration and login
- administrator login
- administrator book creation and deletion
- user deposits
- exact, case-insensitive title search
- book rental for `2.00` deposit units
- serialized `User` and `Book` persistence
- text indexes for users, administrators, and the catalogue

## Build And Test

From the repository root:

```bash
./mvnw -pl course-project test
./mvnw verify
```

## Run

```bash
./mvnw -q -pl course-project package
java -jar course-project/target/virtual-library.jar --data-dir course-project/data
```

Initialize an administrator before the first administrator login:

```bash
java -jar course-project/target/virtual-library.jar \
  --data-dir course-project/data \
  --init-admin admin
```

Use `--help` for startup options.

## Sample User Session

Example input:

```text
3
alice
alice@example.com
Password1
alice
Password1
1
10.50
3
4
```

Important expected output:

```text
Registration successful. Please log in.
User login successful.
Current deposit: 10.50
User logged out.
Goodbye.
```

Validation and authentication failures are printed to standard error, for
example:

```text
Invalid username or password. Check both values and try again.
```

## Runtime Data

The selected data directory contains:

```text
data/
├── admins.txt
├── catalogue.txt
├── users.txt
├── books/
│   └── <isbn>.ser
└── users/
    └── <uuid>.ser
```

Text files use UTF-8. `users.txt` stores `uuid,username`; `catalogue.txt`
stores `title,isbn`; `admins.txt` stores `username,password-hash`.

Runtime data and real credentials are ignored by Git. Tests use temporary
directories and do not write into `course-project/data`.

## Validation Decisions

- Usernames contain 3–32 ASCII letters, digits, dots, underscores, or hyphens.
- Passwords contain 8–128 characters with at least one letter and one digit.
- Email addresses receive practical structural validation, not mailbox
  verification.
- ISBN values must pass ISBN-10 or ISBN-13 checksum validation.
- Deposits are positive decimal values with at most two fractional digits.
- Duplicate usernames and ISBNs are rejected.
- Title matching trims whitespace, collapses repeated spaces, and ignores case.
- Duplicate book titles are allowed and returned in catalogue order.
- Administrator logout is provided as a navigation action although the source
  only enumerates the two administrator operations.

## Error Behavior

Normal menus and results are printed to standard output. Validation,
authentication, and storage errors are printed to standard error without raw
stack traces. Startup usage errors return exit code `2`; unrecoverable startup
or storage failures return a non-zero exit code.

See [course-project-requirements.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/course-project-requirements.md:1)
for the requirement mapping and
[course-project-research.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/course-project-research.md:1)
for implementation rationale.
