package edu.bfu.javacourse.hw03classes.task03;

import edu.bfu.javacourse.hw03classes.OutputFormats;
import edu.bfu.javacourse.hw03classes.ValidationException;

import java.math.BigDecimal;

public record Student(String firstName, String lastName, BigDecimal grade, String gender) {
    public Student {
        firstName = requireNonBlank("firstName", firstName);
        lastName = requireNonBlank("lastName", lastName);
        gender = requireNonBlank("gender", gender);
        if (grade == null) {
            throw new ValidationException("Invalid grade value 'null'. Expected a decimal number.");
        }
    }

    public String formatForPrint() {
        return "Student[firstName=%s, lastName=%s, grade=%s, gender=%s]"
                .formatted(firstName, lastName, OutputFormats.formatDecimal(grade), gender);
    }

    private static String requireNonBlank(String fieldName, String value) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + value + "'. Expected a non-blank string."
            );
        }
        return value;
    }
}
