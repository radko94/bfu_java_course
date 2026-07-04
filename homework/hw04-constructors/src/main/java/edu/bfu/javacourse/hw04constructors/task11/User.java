package edu.bfu.javacourse.hw04constructors.task11;

import edu.bfu.javacourse.hw04constructors.Gender;
import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.util.Objects;

public final class User {
    private final String userName;
    private final String password;
    private final String registrationDate;
    private final Gender gender;

    public User(String userName, String password, String registrationDate, Gender gender) {
        this.userName = validateText(userName, "userName");
        this.password = validateText(password, "password");
        this.registrationDate = validateText(registrationDate, "registrationDate");
        this.gender = Objects.requireNonNull(gender, "gender must not be null");
    }

    public String print() {
        return "User[userName=%s, password=%s, registrationDate=%s, gender=%s]"
                .formatted(userName, password, registrationDate, gender);
    }

    private static String validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a non-blank string.".formatted(fieldName, value));
        }
        return value;
    }
}
