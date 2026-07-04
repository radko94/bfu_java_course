# BFU Java Course Instructions

## Source Priority

For homework modules, use sources in this order:

1. `.resources/homework/*.docx`
2. `docs/homework-tasks.yaml`
3. the nearest `AGENTS.md` in the current subtree
4. module and root `README.md`
5. `docs/java-research.md` and `docs/implementation-standards.md`

For the course project, use sources in this order:

1. `.resources/course-project/*.docx`
2. `docs/course-project-requirements.md`
3. `course-project/AGENTS.md`
4. `course-project/README.md` and the root `README.md`
5. `docs/course-project-research.md` and `docs/implementation-standards.md`

If sources disagree, the applicable `.docx` file wins.

## Required Reading

Before editing anything, read:

1. `README.md`
2. `docs/project-structure.md`
3. `docs/agent-workflow.md`
4. `docs/homework-tasks.yaml`
5. the nearest `AGENTS.md` for the path you are touching

For work under `course-project/`, also read:

6. `docs/course-project-requirements.md`
7. `docs/course-project-research.md`

## Repository Rules

- Keep each homework document isolated under its own `homework/hwXX-*` directory.
- Never use flat packages for repeated names such as `Student`, `User`, `Date`, `Ship`, or `Point`.
- Shared helpers belong in `homework/shared/` only when reused across modules.
- Keep CLI or console runner code thin; put logic in reusable classes.
- Do not invent a build command if no build file exists yet. Update docs when a build file is added.
- Once a build file exists, every runnable task must have a documented command, documented sample input, and documented expected output.

## Java Rules

- Default build target: Java 21 LTS until the course environment confirms Java 25 support.
- Preferred upgrade target after confirmation: Java 25 LTS.
- Do not use preview features by default.
- Prefer `Path` and `Files` over legacy `File`.
- Prefer immutable value objects, `record`s, and `enum`s when they fit the assignment wording.
- Use `BigDecimal` for money-like calculations unless a task explicitly requires `double`.

## CLI Rules

- Treat the homework apps as Java console applications unless the source document explicitly requires something else.
- Print normal results, `--help`, and usage examples to standard output.
- Print user-facing error messages to standard error.
- Return exit code `0` on success and non-zero exit codes on validation, usage, or runtime failures.
- Error messages must say what failed, include the offending value when available, state the expected format or range, and explain the next corrective action.
- Keep user-facing CLI errors concise and actionable; wrap low-level exceptions with domain-specific messages instead of leaking raw stack-trace text by default.
- If a task reads interactive input, validation failures must identify the exact field or argument that failed.

## Testing Rules

- Every task needs unit tests.
- Target 100% line and branch coverage per homework module.
- Coverage is not enough by itself; behavior must match the original Bulgarian task wording.
- File and serialization tasks must use temporary directories and round-trip tests.
- Test success paths, validation failures, boundary conditions, parsing failures, and output formatting with equal rigor.
- For runnable console tasks, test standard output, standard error, and exit codes separately.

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
- run instructions, sample inputs, and expected outputs are documented for every runnable task
- no package collision or undocumented interpretation remains
