# BFU Java Course

This repository is the execution scaffold for a BFU university Java course. It organizes the homework documents currently stored in `.resources/homework/`, defines a Codex/sub-agent workflow for parallel implementation, and contains the virtual-library semester project defined in `.resources/course-project/`.

The repository now contains the planning layer plus implemented homework modules for `hw00` through `hw08`. The source-of-truth task inventory is documented in [docs/homework-catalog.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/homework-catalog.md:1), derived from the homework `.docx` files.

The implementation approach for the homework modules is:

- thin console entry points
- reusable module-local logic
- shared helpers only when at least two modules genuinely reuse them
- unit tests that cover both successful behavior and reasonable failure behavior
- minimal third-party dependencies, favoring the JDK and local implementations

## What Is Here

- [AGENTS.md](/home/rapostolov/Desktop/programing/bfu_java_course/AGENTS.md:1): repository-wide agent rules and execution model
- [.codex/config.toml](/home/rapostolov/Desktop/programing/bfu_java_course/.codex/config.toml:1): project-scoped Codex thread and instruction settings
- [.codex/agents](/home/rapostolov/Desktop/programing/bfu_java_course/.codex/agents/project-manager.toml:1): Codex-native custom agent definitions
- [docs/project-structure.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/project-structure.md:1): current file and package layout
- [docs/agent-workflow.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/agent-workflow.md:1): PM, QA, and paired worker orchestration
- [docs/homework-tasks.yaml](/home/rapostolov/Desktop/programing/bfu_java_course/docs/homework-tasks.yaml:1): machine-readable homework inventory and default worker splits
- [docs/course-project-requirements.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/course-project-requirements.md:1): normalized virtual-library requirements and interpretation decisions
- [docs/course-project-research.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/course-project-research.md:1): implementation research and source links
- [docs/implementation-standards.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/implementation-standards.md:1): Java, testing, coverage, and design guidance
- [docs/java-research.md](/home/rapostolov/Desktop/programing/bfu_java_course/docs/java-research.md:1): current Java/tooling research summary
- [pom.xml](/home/rapostolov/Desktop/programing/bfu_java_course/pom.xml:1): parent Maven build
- [mvnw](/home/rapostolov/Desktop/programing/bfu_java_course/mvnw:1) and [.mvn/wrapper/maven-wrapper.properties](/home/rapostolov/Desktop/programing/bfu_java_course/.mvn/wrapper/maven-wrapper.properties:1): committed Maven Wrapper
- `homework/`: implemented homework module directories plus the shared homework area
- `course-project/`: Java 21 console application for the file-backed virtual library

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

## Run Model

Implemented modules expose:

- a small console entry point for the task runners
- unit tests for every task
- a module README explaining what was solved and how to run it
- explicit sample input, output, and invalid-input examples
- action-based tests that verify both result behavior and failure behavior

Current commands:

```bash
./mvnw verify
./mvnw -q -pl homework/hw05-arraylist package
java -jar homework/hw05-arraylist/target/hw05-arraylist.jar --help
./mvnw -q -pl course-project package
java -jar course-project/target/virtual-library.jar --help
```

Homework modules are available under:

- [hw00-basics](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw00-basics/README.md:1)
- [hw01-arrays](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw01-arrays/README.md:1)
- [hw02-methods](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw02-methods/README.md:1)
- [hw03-classes](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw03-classes/README.md:1)
- [hw04-constructors](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw04-constructors/README.md:1)
- [hw05-arraylist](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw05-arraylist/README.md:1)
- [hw06-inheritance](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw06-inheritance/README.md:1)
- [hw07-multilevel-inheritance](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw07-multilevel-inheritance/README.md:1)
- [hw08-file-io](/home/rapostolov/Desktop/programing/bfu_java_course/homework/hw08-file-io/README.md:1)
