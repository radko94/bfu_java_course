# Implementation Standards

## Java Version Policy

- Safe repository default when the grader is unknown: Java 21 LTS
- Preferred target once the environment is confirmed: Java 25 LTS
- Local development on a newer JDK is fine, but the compiled release should target the selected LTS version explicitly with `--release`
- Do not enable preview features unless a task explicitly requires them and the README explains how to run them

## Source And Interpretation Policy

- The original `.resources/homework/*.docx` files are the source of truth.
- `docs/homework-tasks.yaml` is the machine-readable planning layer derived from those documents.
- If a behavior is ambiguous, document the interpretation in the module README and local `AGENTS.md`.
- Do not replace assignment fidelity with generic “best practice” when the homework wording is specific.

## Style and Architecture

- Keep console runners thin.
- Put core logic in reusable methods or services.
- Favor immutable state when task semantics allow it.
- Prefer `record`s for small immutable value carriers.
- Prefer `enum`s for closed sets like gender, account status, ship type, or worker specialty when the homework wording allows it.
- Keep package boundaries strict to avoid collisions between repeated names like `Student`, `User`, `Date`, and `Ship`.

## Design Pattern Guidance

Only use patterns where they make the code simpler or safer:

- `Factory` or static factory methods: good for task runner creation or validated object construction
- `Strategy`: good when a module contains several interchangeable calculation rules
- `Template Method`: reasonable for shared console-runner or hierarchy-printing workflows
- `Builder`: only when constructor argument lists become hard to read
- `Value Object`: strongly recommended for date, time, point, rational number, and money-like data

Avoid adding patterns only because they are academically recognizable.

## CLI And Error Message Guidance

- Treat homework runners as console-first applications.
- Print successful results and help text to standard output.
- Print user-facing validation and runtime errors to standard error.
- Use exit code `0` for success and non-zero exit codes for failures.
- Structure CLI errors as:
  - what failed
  - the offending value or field when known
  - the expected format, range, or rule
  - the next corrective action when it is not obvious
- Prefer messages such as `Invalid month value '13'. Expected an integer from 1 to 12.` over vague output such as `Error` or raw parser exceptions.
- Keep stack traces out of normal user-facing flows; preserve causes in code so tests and debugging can still inspect them.
- Support `--help` for every runnable entry point once build tooling exists.

## Data Structure Guidance

- Use primitive arrays for the array homework unless a task explicitly asks for collections.
- Use `ArrayList` for list tasks.
- Use `LinkedHashMap` for frequency counting when output order should follow input order.
- Use `Set` only when uniqueness is part of the requirement.
- Prefer `Deque` over legacy `Stack` if stack behavior is ever needed.

## Reuse Guidance

- Reuse data structures and algorithms only when the shared code is generic and clearly needed by at least two modules.
- Keep homework-specific domain types such as `Student`, `Date`, `Point`, `Ship`, and `User` module-local unless a documented repository decision explicitly allows sharing.
- Good candidates for `homework/shared/` include:
  - CLI validation and parsing helpers
  - output-formatting helpers
  - small math helpers such as prime checks or Euclidean-distance helpers
  - test fixtures for standard output, standard error, and exit-code assertions
  - file and serialization test helpers
- Bad candidates for `homework/shared/` include:
  - one-off task algorithms
  - module-specific inheritance hierarchies
  - homework models shared only to avoid duplication
- Prefer duplication over premature abstraction when the second use site is still speculative.

## Module Strategy

- Implement modules as thin console applications over reusable module-local logic.
- Keep reusable helpers small, explicit, and easy to test in isolation.
- Prefer action-based tests:
  - assert the user-visible result when the action succeeds
  - assert a reasonable error message, stream, and exit code when the action fails
- Treat security as part of correctness:
  - avoid unnecessary third-party dependencies
  - prefer JDK APIs and local implementations
  - keep file-system behavior scoped and validated

## API Guidance

- Prefer `java.nio.file.Path` and `java.nio.file.Files` over `java.io.File`.
- Use try-with-resources for all I/O streams and readers/writers.
- Prefer `java.time` types over legacy date/time types when the assignment does not force a custom class.
- Use `Math` and clear helper methods for geometric calculations.
- For money-like values, prefer `BigDecimal` unless the assignment explicitly requires primitive numeric fields.

## Testing Guidance

- Use JUnit Jupiter 6.x as the default test style.
- Centralize test versions through the JUnit BOM once a parent build is added.
- Prefer parameterized tests for algorithm-heavy tasks.
- Use `assertAll` for multi-field object validation.
- Test validation failures as explicitly as success cases.
- Test copy constructors for deep or independent state behavior where relevant.
- For file and serialization tasks, include round-trip tests and negative-path tests.
- For console runners, capture and assert standard output, standard error, and process exit codes separately.
- Prefer multiple positive and negative examples over a single “happy path” assertion.
- Boundary-value and malformed-input cases should be first-class tests, not afterthoughts.

## Build Guidance

- Prefer Maven for this repository unless the course already mandates Gradle.
- Add the Maven Wrapper when the first build file is committed.
- Set the compiler release explicitly rather than relying on the local JDK default.
- Once build tooling exists, centralize coverage and test plugin versions in the parent build.

## Context Discipline For Codex

- Prefer precise searches and narrow file reads.
- Keep subagent prompts bounded and role-specific.
- Use read-only agents for planning and QA.
- Avoid parallel write-heavy work in the same file tree.
- Summarize investigation output instead of pasting raw logs into the main thread.

## Coverage Policy

Every homework module should eventually enforce:

- 100% line coverage
- 100% branch coverage
- no untested public task behavior

Coverage is necessary but not sufficient. QA must also verify:

- console output shape
- adherence to the Bulgarian task wording
- edge cases and invalid input behavior

## Documentation Policy

Every module README should include:

- the original source document name
- which tasks are implemented there
- how to run them
- sample input and expected output
- error-message examples for invalid input when the task is runnable from the console
- any justified interpretation decisions
