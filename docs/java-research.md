# Java Research Snapshot

Date of research: 2026-06-28

## Practical Recommendation

- If the university grader or lab machines are unknown, set the repository build target to Java 21 LTS first.
- If the environment is confirmed, move the repository build target to Java 25 LTS, which is the current LTS release.
- Avoid preview features by default even though the local environment currently has OpenJDK 26 installed.

## Key Findings

### JDK Release Guidance

- Oracle lists Java SE 25 as an LTS release on the official support roadmap.
- Oracle’s download page currently states that JDK 26 is the latest release line.
- The local machine currently reports `openjdk version "26.0.1" 2026-04-21`, so local development can use JDK 26 while the repository still compiles to Java 21.

Repository rule:

- develop on JDK 26 if convenient
- compile and test against Java 21 when compatibility is still unknown
- move the target to Java 25 once the course environment confirms support

### Testing Guidance

- JUnit 6.1.1 is the current generation recommended by the research pass, with Java 17+ as the floor.
- The parent build uses the JUnit BOM to keep Jupiter artifacts aligned.
- JUnit’s current user guide is hosted under `docs.junit.org/current/user-guide/`, which remains the right reference point for current Jupiter features and parameterized testing support.
- Use temporary directories and round-trip tests for file-system tasks.

### Build Guidance

- Maven 3.9.16 is the current Apache recommended stable release from the research pass.
- The committed Maven Wrapper pins Maven 3.9.16 for reproducible builds.
- Maven remains the most predictable build choice for a multi-module coursework repository because it is simple, explicit, and widely supported in IDEs and university labs.
- Use `maven-surefire-plugin` 3.5.5 or newer and pin the compiler `--release`.
- Use the parent build to centralize test, coverage, and static-analysis configuration.

### Static Analysis Guidance

- Checkstyle is still useful for baseline consistency, but Java parser support can lag behind the newest language releases.
- Static analysis should support the codebase, not block simple coursework progress.
- Keep style rules conservative and syntax choices mainstream.

### Coverage Guidance

- JaCoCo 0.8.15 is a current stable choice and officially supports Java 26 according to the research pass.
- Use coverage checks as a gate, but do not treat 100% coverage as proof that task behavior is correct.

### API Guidance

- Prefer NIO file APIs (`Path`, `Files`) and try-with-resources.
- Prefer `record`s for immutable data holders when task semantics allow them.
- Prefer `enum`s for constrained categorical values.
- Prefer `java.time` over legacy date/time APIs when the task does not explicitly define a custom type.

### CLI Error Message Guidance

- GNU’s standards distinguish normal output from diagnostics: help and usage belong on standard output, while errors belong on standard error.
- CLIG recommends that errors be actionable and explain how the user can recover instead of only saying that something failed.
- Picocli’s exception-handling model fits the repository well because it supports centralized parameter-validation errors, usage help, and process exit codes without pushing parsing logic into the task implementations.
- Oracle’s exception APIs reinforce keeping a useful detail message on thrown exceptions while still preserving the underlying cause for debugging.

Repository rule:

- document a runnable command for each task
- expose `--help` once a task has a CLI entry point
- keep success output, diagnostics, and exit codes testable as separate concerns
- prefer domain-specific validation messages over raw `NumberFormatException` or stack-trace output

## Sources

- Oracle Java SE Support Roadmap: https://www.oracle.com/java/technologies/java-se-support-roadmap.html
- Oracle Java Downloads: https://www.oracle.com/java/technologies/downloads/
- Oracle JDK 26.0.1 Release Notes: https://www.oracle.com/java/technologies/javase/26-0-1-relnotes.html
- Oracle `Throwable` Javadoc: https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Throwable.html
- JUnit 6.1.1 Overview: https://docs.junit.org/6.1.1/overview.html
- JUnit 6.1.1 Build Support: https://docs.junit.org/6.1.1/running-tests/build-support.html
- JUnit User Guide: https://docs.junit.org/current/user-guide/
- Apache Maven Download: https://maven.apache.org/download.cgi
- Maven Wrapper: https://maven.apache.org/tools/wrapper/
- Maven Checkstyle Plugin: https://maven.apache.org/plugins/maven-checkstyle-plugin/
- Maven Compiler `--release`: https://maven.apache.org/plugins/maven-compiler-plugin/examples/set-compiler-release.html
- JaCoCo Project: https://www.jacoco.org/jacoco/
- JaCoCo Maven Plugin: https://www.jacoco.org/jacoco/trunk/doc/maven.html
- Maven Surefire Plugin: https://maven.apache.org/surefire/maven-surefire-plugin/
- Maven Compiler Plugin: https://maven.apache.org/plugins/maven-compiler-plugin/
- OpenJDK JDK 26 project page: https://jdk.java.net/26/
- GNU Coding Standards, Program Behavior: https://www.gnu.org/prep/standards/html_node/Program-Behavior.html
- GNU Coding Standards, Command-Line Interfaces: https://www.gnu.org/prep/standards/html_node/Command_002dLine-Interfaces.html
- Command Line Interface Guidelines: https://clig.dev/
- Picocli Quick Guide: https://picocli.info/quick-guide.html
