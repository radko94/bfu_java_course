# BFU Java Course Agent Guide

This repository is a planning and execution scaffold for university Java homework and a future course project. The canonical homework sources are the `.docx` files under `.resources/homework/`.

## Primary Goals

- Implement every homework task from `.resources/homework/`.
- Keep each homework document isolated in its own module directory under `homework/`.
- Require unit tests for every task.
- Target 100% line and branch coverage per homework module, while also validating the original task requirements.
- Reserve a clean `course-project/` area for the later semester project.

## Default 6-Agent Execution Model

Use a hard cap of 6 active agents by default:

1. `Project Manager`
2. `QA`
3. `Document Worker A`
4. `Document Worker B`
5. `Document Worker A`
6. `Document Worker B`

Interpretation:

- One PM agent coordinates the backlog, naming, ownership, and dependencies.
- One QA agent validates correctness, test quality, coverage, and README/sample completeness.
- Two A/B implementation pairs work in parallel.
- Each pair owns one homework document stream at a time.
- If QA is idle after a checkpoint, the PM may temporarily repurpose that capacity for a third implementation pair, but the default mode stays at 6 total agents.

## Required Reading Before Coding

Every agent must read, in order:

1. `README.md`
2. `docs/project-structure.md`
3. `docs/homework-catalog.md`
4. `docs/implementation-standards.md`
5. `docs/java-research.md`

Then role-specific prompts under `.codex/agents/`.

## Ownership Rules

- Never use flat packages for reused names like `Student`, `User`, `Date`, `Ship`, or `Point`.
- Put each homework document in its own module directory under `homework/`.
- Within a document, split ownership by task number bands so paired agents do not edit the same files.
- Shared helpers belong in `homework/shared/`.
- File I/O and serialization helpers must stay separate from console runners.
- Do not force design patterns into trivial exercises. Use them where they clarify the model or remove duplication.

## Coding Rules

- If the instructor or CI environment is unknown, default the repository build target to Java 21 LTS for maximum compatibility.
- If the course environment is confirmed to support it, promote the repository build target to Java 25 LTS, which is the current LTS release.
- Local development may use a newer JDK, but compilation should target the chosen LTS release explicitly.
- Do not use preview features by default.
- Prefer `Path` and `Files` over legacy `File` APIs.
- Prefer immutable value objects, `record`s, and `enum`s when the assignment allows them.
- Keep console input/output thin; place the actual logic in reusable services or utility classes.
- Use `LinkedHashMap` when task output order matters.
- Use `BigDecimal` for monetary calculations unless the assignment explicitly requires `double`; if so, document the tradeoff in the module README.

## Testing Rules

- Every task needs dedicated unit tests.
- Use JUnit Jupiter 6.x with the JUnit BOM once the build file is created.
- Favor parameterized tests for algorithmic exercises.
- For file tasks, use temporary directories and round-trip tests.
- Coverage gates are not enough on their own. QA must verify that the behavior matches the original Bulgarian task text.
- Each homework module should eventually include:
  - production code
  - tests
  - task README
  - sample input or dummy data under test resources

## Delivery Workflow

1. PM picks the next 1-2 homework documents from `docs/homework-catalog.md`.
2. PM assigns disjoint task ranges to paired workers.
3. Each worker researches the most suitable data structures and patterns for assigned tasks, using official or primary sources when the choice is nontrivial.
4. Workers implement code, tests, and module README updates.
5. QA validates task-by-task correctness, sample data, and coverage.
6. PM closes the document only after QA signs off.

## Role Prompts

- `.codex/agents/project-manager.md`
- `.codex/agents/qa.md`
- `.codex/agents/document-worker-a.md`
- `.codex/agents/document-worker-b.md`

## Ground Truth

When documentation and homework wording disagree, the original `.resources/homework/*.docx` files win.
