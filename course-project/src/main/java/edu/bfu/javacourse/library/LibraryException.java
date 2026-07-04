package edu.bfu.javacourse.library;

/**
 * Domain-facing exception with a concise message suitable for CLI output.
 */
public final class LibraryException extends RuntimeException {

    public LibraryException(String message) {
        super(message);
    }

    public LibraryException(String message, Throwable cause) {
        super(message, cause);
    }
}
