# Homework Catalog

This file summarizes the current homework material stored in `.resources/homework/`. The `.docx` files remain the canonical source.

| Module | Source document | Task count | Theme | Notes |
| --- | --- | ---: | --- | --- |
| `hw00-basics` | `Задачи за упражнение(2).docx` | 16 | expressions, conditions, loops, console drawing | includes arithmetic/boolean expressions plus starter control-flow tasks |
| `hw01-arrays` | `javaarrays(1).docx` | 10 | primitive arrays | reverse, aggregates, filtering, frequencies, min/max, primes |
| `hw02-methods` | `javamethods(1).docx` | 9 | standalone methods | geometry, printing, pricing, Vieta equation, averages, recursion |
| `hw03-classes` | `javaclasses(1).docx` | 8 | basic OO models | `Rational`, `Point`, `Student`, `Triangle`, `Time`, `Date`, `Receipt`, `Laptop` |
| `hw04-constructors` | `javaconstr(1).docx` | 11 | constructors, copy constructors, getters/setters | extends the class-modeling work and adds `Delivery`, `Ship`, `User` |
| `hw05-arraylist` | `ArraList(1).docx` | 6 | `ArrayList` and simple collections | pivot split, generated lists, list injection, student search, book catalog |
| `hw06-inheritance` | `javainheritance(1).docx` | 4 | single inheritance | atoms, figures, planets, workers |
| `hw07-multilevel-inheritance` | `javamultiinherianceexercise(1).docx` | 3 | multilevel inheritance | animal, account, and vessel hierarchies |
| `hw08-file-io` | `javafile(1).docx` | 3 | files and serialization | plaintext login, serialized `User`, object serialization |

## Implementation Notes By Module

### `hw00-basics`

- Keep one small runner per task or a task registry with numbered entry points.
- Use straightforward loops and conditionals.
- Do not overengineer the expression-printing tasks.

### `hw01-arrays`

- Prefer pure utility methods over inlined logic in `main`.
- Likely useful structures: primitive arrays, helper validators, `LinkedHashMap` for occurrence counting.

### `hw02-methods`

- Keep methods stateless.
- Prefer parameterized tests.
- For console-printing methods, separate formatter generation from console output where possible.

### `hw03-classes`

- Treat this module as the baseline model vocabulary.
- Watch for collisions with Java platform names like `Date`.

### `hw04-constructors`

- Reuse concepts from `hw03-classes`, but do not create package collisions.
- Copy-constructor behavior must be tested explicitly.

### `hw05-arraylist`

- Use `ArrayList` intentionally; do not replace list exercises with arrays.
- Student search should document case sensitivity and duplicate-name behavior.

### `hw06-inheritance`

- Keep each hierarchy isolated in its own package.
- The `Figure` family is the highest-risk area for formula mistakes; test aggressively.

### `hw07-multilevel-inheritance`

- The source document describes multilevel inheritance, not true multiple inheritance.
- Model the hierarchy in valid Java terms and document that interpretation.

### `hw08-file-io`

- Keep persistence under test resources or temporary directories.
- This module may reuse stable `User` or date-related value objects from earlier work only if PM signs off on the dependency.
