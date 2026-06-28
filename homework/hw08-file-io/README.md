# hw08-file-io

## Source

- document: `.resources/homework/javafile(1).docx`
- theme: file I/O and serialization

## Planned Scope

- plaintext registration/login with one file per user
- serialized `User` registration/login
- serialization of objects from earlier exercises

## Planned Structure

- package root: `edu.bfu.javacourse.hw08fileio`
- use `Path`, `Files`, and try-with-resources
- keep persistence logic and CLI logic separate

## Notes

- all file behavior should be tested with temporary directories
- PM must decide whether to reuse a `User` model or keep a module-local one
