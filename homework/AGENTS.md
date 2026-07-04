# Homework Instructions

## Scope

These rules apply to everything under `homework/`.

## Source Priority

Use:

1. the assigned `.resources/homework/*.docx`
2. `docs/homework-tasks.yaml`
3. this file
4. the module-local `AGENTS.md`
5. the module `README.md`

## Module Boundaries

- Each `hwXX-*` directory maps to exactly one source homework document.
- Do not mix task implementations across modules.
- Shared code belongs in `homework/shared/` only if at least two modules reuse it.

## Worker Ownership

- Default worker split is defined in `docs/homework-tasks.yaml`.
- Worker A and Worker B must not edit the same production or test files.
- If a module needs a different split, the PM must document it before coding starts.

## Delivery Rules

- Every implemented task needs tests.
- Every module must keep its README aligned with the implemented scope.
- Add sample input or dummy data when a task becomes runnable.
- Document every interpretation that is not explicit in the original homework text.
- Document how to run every runnable task from the command line.
- Include multiple sample inputs and expected outputs per task in the module README or task-level docs.
- Console-task tests must cover success, invalid input, error messages, standard streams, and exit codes.
