package edu.bfu.javacourse.hw08fileio.task02.model;

import edu.bfu.javacourse.hw08fileio.ValidationException;
import java.io.Serial;
import java.io.Serializable;

public record User(String nickname, String password) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public User {
        if (nickname == null || nickname.isBlank()) {
            throw new ValidationException("Invalid nickname value. Expected a non-blank nickname.");
        }
        if (password == null || password.isBlank()) {
            throw new ValidationException("Invalid password value. Expected a non-blank password.");
        }
    }
}
