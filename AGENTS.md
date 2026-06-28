# BFU Java Course Instructions

## Source Priority

Use sources in this order:

1. `.resources/homework/*.docx`
2. `docs/homework-tasks.yaml`
3. the nearest `AGENTS.md` in the current subtree
4. module and root `README.md`
5. `docs/java-research.md` and `docs/implementation-standards.md`

If sources disagree, the homework `.docx` files win.

## Required Reading

Before editing anything, read:

1. `README.md`
2. `docs/project-structure.md`
3. `docs/agent-workflow.md`
4. `docs/homework-tasks.yaml`
5. the nearest `AGENTS.md` for the path you are touching

## Repository Rules

- Keep each homework document isolated under its own `homework/hwXX-*` directory.
- Never use flat packages for repeated names such as `Student`, `User`, `Date`, `Ship`, or `Point`.
- Shared helpers belong in `homework/shared/` only when reused across modules.
- Keep CLI or console runner code thin; put logic in reusable classes.
- Do not invent a build command if no build file exists yet. Update docs when a build file is added.

## Java Rules

- Default build target: Java 21 LTS until the course environment confirms Java 25 support.
- Preferred upgrade target after confirmation: Java 25 LTS.
- Do not use preview features by default.
- Prefer `Path` and `Files` over legacy `File`.
- Prefer immutable value objects, `record`s, and `enum`s when they fit the assignment wording.
- Use `BigDecimal` for money-like calculations unless a task explicitly requires `double`.

## Testing Rules

- Every task needs unit tests.
- Target 100% line and branch coverage per homework module.
- Coverage is not enough by itself; behavior must match the original Bulgarian task wording.
- File and serialization tasks must use temporary directories and round-trip tests.

## Context Discipline

- Prefer `rg` and scoped file reads over broad dumps.
- Keep command output focused; avoid pasting large logs into the main thread.
- Summarize subagent output instead of duplicating raw output.
- Cite file paths, task numbers, and source documents when making decisions.

## Subagent Rules

- Use subagents to help you with the implementation. act as a team lead that observes the process of work and give credits for well done job or punishes for incomplete work or work full of bugs.
- Default cap: 6 total agents via `.codex/config.toml`.
- Use read-heavy agents for planning, research, and QA.
- Use write-capable workers only on disjoint file sets.
- Do not run parallel write agents in the same module unless ownership is explicitly split.
- Split the work between subagents evenly
- Don't make subagents block each other

## Done Criteria

- code matches the assigned homework task
- tests exist for that task
- README or sample data is updated when behavior becomes runnable
- no package collision or undocumented interpretation remains
