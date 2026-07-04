package edu.bfu.javacourse.hw04constructors;

public final class ValidationException extends IllegalArgumentException {
    public ValidationException(String message) {
        super(message);
    }
}
