# Project Structure

## Planned Repository Layout

```text
.
├── AGENTS.md
├── README.md
├── docs/
│   ├── agent-workflow.md
│   ├── homework-catalog.md
│   ├── implementation-standards.md
│   ├── java-research.md
│   └── project-structure.md
├── .codex/
│   ├── agents/
│   │   ├── document-worker-a.md
│   │   ├── document-worker-b.md
│   │   ├── project-manager.md
│   │   └── qa.md
│   └── templates/
│       ├── module-readme-template.md
│       └── task-readme-template.md
├── homework/
│   ├── README.md
│   ├── shared/
│   ├── hw00-basics/
│   ├── hw01-arrays/
│   ├── hw02-methods/
│   ├── hw03-classes/
│   ├── hw04-constructors/
│   ├── hw05-arraylist/
│   ├── hw06-inheritance/
│   ├── hw07-multilevel-inheritance/
│   └── hw08-file-io/
└── course-project/
    └── README.md
```

## Per-Module Layout

Each homework module should eventually follow:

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

## Shared Area

Use `homework/shared/` for reusable material only when it is clearly cross-cutting:

- input parsing helpers
- formatting helpers
- assertion or test fixtures
- serialization helpers reused by multiple modules

Do not move exercise-specific logic into shared code just to look more architectural.

## Course Project Reservation

`course-project/` is intentionally separate from the homework modules.

That area should later hold:

- its own README
- its own source tree
- any project-specific build or resource files
- design notes and domain-specific documentation
