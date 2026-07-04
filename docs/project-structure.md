# Project Structure

## Repository Layout

```text
.
├── .codex/
│   ├── agents/
│   │   ├── document-worker-a.toml
│   │   ├── document-worker-b.toml
│   │   ├── project-manager.toml
│   │   └── qa-reviewer.toml
│   ├── config.toml
│   └── templates/
│       ├── module-readme-template.md
│       └── task-readme-template.md
├── AGENTS.md
├── README.md
├── docs/
│   ├── agent-workflow.md
│   ├── homework-catalog.md
│   ├── homework-tasks.yaml
│   ├── implementation-standards.md
│   ├── java-research.md
│   └── project-structure.md
├── homework/
│   ├── AGENTS.md
│   ├── README.md
│   ├── shared/
│   │   ├── AGENTS.md
│   │   └── README.md
│   ├── hw00-basics/
│   │   ├── AGENTS.md
│   │   └── README.md
│   ├── hw01-arrays/
│   │   ├── AGENTS.md
│   │   └── README.md
│   ├── hw02-methods/
│   │   ├── AGENTS.md
│   │   └── README.md
│   ├── hw03-classes/
│   │   ├── AGENTS.md
│   │   └── README.md
│   ├── hw04-constructors/
│   │   ├── AGENTS.md
│   │   └── README.md
│   ├── hw05-arraylist/
│   │   ├── AGENTS.md
│   │   └── README.md
│   ├── hw06-inheritance/
│   │   ├── AGENTS.md
│   │   └── README.md
│   ├── hw07-multilevel-inheritance/
│   │   ├── AGENTS.md
│   │   └── README.md
│   └── hw08-file-io/
│       ├── AGENTS.md
│       └── README.md
└── course-project/
    ├── AGENTS.md
    ├── README.md
    ├── pom.xml
    └── src/
        ├── main/java/edu/bfu/javacourse/library/
        │   ├── cli/
        │   ├── model/
        │   ├── persistence/
        │   ├── security/
        │   ├── service/
        │   └── validation/
        └── test/java/edu/bfu/javacourse/library/
```

## Per-Module Layout

Each homework module follows:

```text
homework/hwXX-name/
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       └── edu/bfu/javacourse/hwXXname/
│   └── test/
│       ├── java/
│       │   └── edu/bfu/javacourse/hwXXname/
│       └── resources/
│           └── samples/
```

## Package Naming Rules

- Use `edu.bfu.javacourse` as the root namespace.
- Use one package subtree per homework module.
- Add subpackages by theme, for example:
  - `...task01`
  - `...task02`
  - `...model`
  - `...runner`
  - `...io`

Avoid cross-module type leakage unless the PM explicitly defines a shared contract.

## Instruction Layering

Codex reads instructions from root to the current directory. This repository intentionally uses:

- a concise root `AGENTS.md`
- one `AGENTS.md` under `homework/`
- one `AGENTS.md` per homework module
- one `AGENTS.md` under `course-project/`
- project-scoped custom agents under `.codex/agents/*.toml`

## Shared Area

Use `homework/shared/` for reusable material only when it is clearly cross-cutting:

- input parsing helpers
- formatting helpers
- assertion or test fixtures
- serialization helpers reused by multiple modules

Do not move exercise-specific logic into shared code just to look more architectural.

## Course Project

`course-project/` is intentionally separate from the homework modules.

It implements the virtual-library brief from
`.resources/course-project/javaprojectlibrary(1).docx` as a Java 21 console
application. Its source, tests, runtime data, and package namespace remain
independent from all homework modules.
