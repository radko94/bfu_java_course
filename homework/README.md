# Homework Modules

This directory holds the Java homework implementations derived from `.resources/homework/`.

Execution guidance for this subtree lives in [AGENTS.md](/home/rapostolov/Desktop/programing/bfu_java_course/homework/AGENTS.md:1). Exact module task splits and source mappings live in [docs/homework-tasks.yaml](/home/rapostolov/Desktop/programing/bfu_java_course/docs/homework-tasks.yaml:1).

Each implemented module should contain:

- task implementations
- unit tests
- sample input data
- a module README explaining the solved tasks and run commands
- a module-local `AGENTS.md` with source document, package root, and worker ownership
- documented invalid-input behavior when the task is runnable from the console

Current modules:

- `hw00-basics` implemented
- `hw01-arrays` implemented
- `hw02-methods` implemented
- `hw03-classes` implemented
- `hw04-constructors` implemented
- `hw05-arraylist` implemented
- `hw06-inheritance` implemented
- `hw07-multilevel-inheritance` implemented
- `hw08-file-io` implemented
- `shared`

Current verification command:

```bash
./mvnw verify
```

Shared-code policy:

- keep exercise-specific algorithms inside their module
- move helpers into `homework/shared/` only after a second real use site appears
- good shared candidates are validators, output formatters, console-test fixtures, and file-test helpers
