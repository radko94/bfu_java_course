# Course Project Research

Research date: 2026-07-04.

## Decisions

### Java And Build

- Target Java 21 LTS, matching the repository policy.
- Add the project as an independent Maven reactor module.
- Keep third-party dependencies limited to JUnit for tests.

Maven's reactor supports aggregating independent modules and selecting a module
with `-pl`.

### File Persistence

- Use `Path` and `Files`, not legacy `File`.
- Write replacement files to a temporary sibling and move them over the target.
- Request `ATOMIC_MOVE`, with a documented fallback when the filesystem does
  not support atomic moves.
- Encode text indexes as UTF-8.

### Required Java Serialization

The assignment explicitly requires `.ser` files, so Java serialization is
retained. Oracle warns that deserializing untrusted input is inherently
dangerous. Every object input stream therefore receives a narrow,
stream-specific `ObjectInputFilter` with graph and byte limits.

Serialization is only used for application-owned `User` and `Book` files. It is
not treated as a general-purpose interchange format.

### Password Storage

NIST recommends salted, iteratively hashed password verifiers. OWASP currently
recommends 600,000 iterations for PBKDF2-HMAC-SHA-256. User and administrator
records therefore store a versioned PBKDF2 string containing the algorithm,
iteration count, random salt, and derived hash.

### Money

Use `BigDecimal` parsed from decimal strings. Numeric comparisons use
`compareTo`, avoiding binary floating-point errors and scale-sensitive
`equals` behavior.

### Data Structures And Algorithms

- `HashMap<String, UUID>` indexes normalized usernames.
- `HashMap<String, List<CatalogueEntry>>` indexes normalized titles.
- `HashSet<String>` detects duplicate identifiers.
- `ArrayList` preserves file/catalogue order.
- ISBN-10 and ISBN-13 checksum validation provides one small, explainable
  custom algorithm.

A trie, balanced tree, graph, database, and custom sorting implementation would
not improve the stated requirements and are intentionally excluded.

### Testing

Persistence tests use JUnit temporary directories. Tests cover behavior and
failure modes, not only coverage percentages.

## Primary Sources

- Oracle Java 21 `ObjectInputFilter`:
  https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/ObjectInputFilter.html
- Oracle Java 21 serialization filtering guide:
  https://docs.oracle.com/en/java/javase/21/core/java-serialization-filters.html
- Oracle Java 21 serialization specification:
  https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/index.html
- Oracle Java NIO file move guidance:
  https://docs.oracle.com/javase/tutorial/essential/io/move.html
- Oracle Java 21 `BigDecimal`:
  https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html
- NIST SP 800-63B:
  https://pages.nist.gov/800-63-4/sp800-63b.html
- OWASP Password Storage Cheat Sheet:
  https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html
- Maven multi-module guide:
  https://maven.apache.org/guides/mini/guide-multiple-modules.html
- JUnit User Guide:
  https://docs.junit.org/current/user-guide/
