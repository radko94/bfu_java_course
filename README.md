# BFU Java Course

This repository is the execution scaffold for a BFU university Java course. It organizes the homework documents currently stored in `.resources/homework/`, defines a Codex/sub-agent workflow for parallel implementation, and reserves space for the later course project.

At the moment this repository contains planning, documentation, and agent instructions rather than completed homework implementations. The source-of-truth task inventory is documented in [docs/homework-catalog.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/homework-catalog.md:1), derived from the homework `.docx` files.

## What Is Here

- [AGENTS.md](/home/rapostolov/Desktop/programing/bfu_java_course/AGENTS.md:1): repository-wide agent rules and execution model
- [.codex/config.toml](/home/rapostolov/Desktop/programing/bfu_java_course/.codex/config.toml:1): project-scoped Codex thread and instruction settings
- [.codex/agents](/home/rapostolov/Desktop/programing/bfu_java_course/.codex/agents/project-manager.toml:1): Codex-native custom agent definitions
- [docs/project-structure.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/project-structure.md:1): proposed file and package layout
- [docs/agent-workflow.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/agent-workflow.md:1): PM, QA, and paired worker orchestration
- [docs/homework-tasks.yaml](/home/rapostolov/Desktop/programing/bfu_java_course/docs/homework-tasks.yaml:1): machine-readable homework inventory and default worker splits
- [docs/implementation-standards.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/implementation-standards.md:1): Java, testing, coverage, and design guidance
- [docs/java-research.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/java-research.md:1): current Java/tooling research summary
- `homework/`: planned homework module directories and README placeholders
- `course-project/`: reserved area for the semester project

## Proposed Workflow

Use up to 6 agents total:

1. 1 `Project Manager`
2. 1 `QA`
3. 2 implementation pairs (`A` + `B`, `A` + `B`)

Each pair works on one homework document stream at a time. The PM assigns disjoint task ranges to avoid file conflicts. QA validates both unit tests and the original task requirements.

Codex instruction loading is now layered:

- root [AGENTS.md](/home/rapostolov/Desktop/programing/bfu_java_course/AGENTS.md:1)
- subtree `AGENTS.md` files under [homework](/home/rapostolov/Desktop/programing/bfu_java_course/homework/AGENTS.md:1) and each module
- project-scoped custom agents under [.codex/agents](/home/rapostolov/Desktop/programing/bfu_java_course/.codex/agents/project-manager.toml:1)

## Current Homework Inventory

The repository currently tracks these homework sources:

- introductory expressions and loops
- arrays
- methods
- classes
- constructors
- `ArrayList`
- inheritance
- multilevel inheritance
- file I/O and serialization

See [docs/homework-catalog.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/homework-catalog.md:1) for the full breakdown.
For PM/QA automation and exact worker task splits, use [docs/homework-tasks.yaml](/home/rapostolov/Desktop/programing/bfu_java_course/docs/homework-tasks.yaml:1).

## Planned Run Model

Once homework code is implemented, each module should expose:

- a small console entry point for the task runners
- unit tests for every task
- sample input files under test resources
- a module README explaining what was solved and how to run it

Expected future commands:

```bash
mvn test
mvn verify
```

For now, there is no Java build file committed yet because this stage is focused on repository context, documentation, and agent coordination.
