# Agent Workflow

## Default Team Shape

Use 6 agents total:

1. `Project Manager`
2. `QA`
3. `Document Worker A` for Stream 1
4. `Document Worker B` for Stream 1
5. `Document Worker A` for Stream 2
6. `Document Worker B` for Stream 2

This is the safest default because it preserves both coordination and quality gates while still allowing two homework documents to move forward in parallel.

Codex-native custom agents for this workflow live under `.codex/agents/*.toml`.

## Why Not Three Implementation Pairs By Default

The user asked for PM and QA coverage in addition to parallel implementation. Under a hard cap of 6 total agents, three full implementation pairs would leave no room for those control roles. The default plan therefore uses:

- 2 active implementation pairs
- 1 PM
- 1 QA

Burst mode is allowed:

- after a checkpoint, if QA is idle, the PM may spin up a temporary third pair
- return to the default 6-agent layout before merge or final review

## Pairing Model Inside One Homework Document

Paired workers must not edit the same files.

Recommended split:

- Worker A owns lower or odd-numbered tasks
- Worker B owns upper or even-numbered tasks
- each worker owns production code, tests, and sample data for only those tasks
- shared helpers require PM approval and must land in `homework/shared/`

## Recommended Stream Allocation

- Stream 1: `hw00-basics`, `hw01-arrays`, `hw05-arraylist`
- Stream 2: `hw02-methods`, `hw03-classes`, `hw04-constructors`
- Stream 3, when capacity is available: `hw06-inheritance`, `hw07-multilevel-inheritance`, `hw08-file-io`

Rationale:

- basics, arrays, and lists are low-dependency foundation work
- methods, classes, and constructors share model vocabulary
- inheritance and file/serialization tasks depend more on stable model naming

## PM Checklist

- confirm the assigned source `.docx`
- define package names before coding starts
- split the document into disjoint task ranges
- identify reusable data models
- decide which helpers stay module-local and which are justified for `homework/shared/`
- decide whether a pattern is justified or unnecessary
- identify where online research is needed
- block merges until README, tests, and samples are present
- keep module-local `AGENTS.md` files as the active execution surface for module-specific rules

## QA Checklist

- compare the implementation against the original task wording
- verify unit test completeness and behavior, not only coverage percentages
- check console formatting for tasks with required output
- verify file tasks using temporary directories and serialization round-trips
- challenge unnecessary abstractions or overengineering
- stay read-only by default

## Worker Checklist

- keep the algorithm or domain logic separate from the CLI runner
- write tests before declaring the task done
- add or update sample input and expected output
- document any task ambiguity in the module README
- research nontrivial structure choices before locking them in
- keep shared-helper proposals generic, small, and justified by actual reuse
- stay within the assigned task ownership from `docs/homework-tasks.yaml` or the PM override

## Sandbox Roles

- `project-manager`: read-only
- `qa-reviewer`: read-only
- `document-worker-a`: workspace-write
- `document-worker-b`: workspace-write

Use the read-only roles for planning, research, QA, and reviews. Use the write-capable roles only for disjoint implementation scopes.
