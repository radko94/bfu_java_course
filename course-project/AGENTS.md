# Virtual Library Course Project Instructions

## Source

- Canonical brief: `.resources/course-project/javaprojectlibrary(1).docx`
- Normalized requirements: `docs/course-project-requirements.md`
- Research decisions: `docs/course-project-research.md`
- Package root: `edu.bfu.javacourse.library`

If these sources disagree, the `.docx` brief wins.

## Application Boundary

- Implement a Java 21 console application.
- Keep project code, tests, runtime data, and packages separate from `homework/`.
- Keep the console layer thin. Put authentication, deposits, catalog operations,
  and rental behavior in reusable services.
- Preserve the required `Administration` class as the application facade without
  turning it into a class that owns console and low-level file code.

## Persistence

- Use the required serialized `User` and `Book` files.
- Use `Path`, `Files`, UTF-8, try-with-resources, and atomic replacement where
  supported.
- Apply a stream-specific `ObjectInputFilter` before deserializing.
- Keep runtime data under a configurable data directory; default to
  `course-project/data` when run from the repository root.
- Never use a username, title, or other arbitrary user input directly as a file
  path. User files use generated UUIDs; book files use validated normalized ISBNs.

## Validation And Security

- Hash passwords with salted PBKDF2-HMAC-SHA-256; never serialize plaintext
  passwords.
- Use generic login failures so authentication does not reveal whether an
  account exists.
- Use `BigDecimal` for deposits and the fixed rental price.
- Reject blank fields, malformed email addresses, invalid ISBN checksums,
  non-positive deposits, duplicate usernames, and duplicate ISBNs.

## Data Structures And Algorithms

- Use a `HashMap` index for normalized usernames and book titles.
- Use a `HashSet` for uniqueness checks and `ArrayList` for ordered results.
- Use an ISBN-10/ISBN-13 checksum validator as the only custom nontrivial
  algorithm.
- Do not add tries, balanced trees, graphs, or custom sorting without a new
  requirement.

## Testing

- Use temporary directories for every persistence test.
- Cover serialization round trips, corrupt files, index parsing, authentication,
  deposit boundaries, search, rental success/failure, deletion, CLI output,
  standard error, and process-style exit codes.
- Keep tests deterministic by injecting time, UUID generation, and password
  hashing dependencies where needed.
