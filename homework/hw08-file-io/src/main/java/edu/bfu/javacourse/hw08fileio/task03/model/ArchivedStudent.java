package edu.bfu.javacourse.hw08fileio.task03.model;

import edu.bfu.javacourse.hw08fileio.ValidationException;
import java.io.Serial;
import java.math.BigDecimal;

public record ArchivedStudent(String name, int age, double grade, String gender) implements ArchivedObject {

    @Serial
    private static final long serialVersionUID = 1L;

    public ArchivedStudent {
        if (name == null || name.isBlank()) {
            throw new ValidationException("Invalid student name value. Expected a non-blank name.");
        }
        if (age < 0) {
            throw new ValidationException("Invalid student age value '" + age + "'. Expected a non-negative integer.");
        }
        if (!Double.isFinite(grade) || grade < 0.0d) {
            throw new ValidationException("Invalid student grade value '" + grade + "'. Expected a non-negative number.");
        }
        if (gender == null || gender.isBlank()) {
            throw new ValidationException("Invalid student gender value. Expected a non-blank gender.");
        }
    }

    @Override
    public String describe() {
        return "ArchivedStudent{name='%s', age=%d, grade=%s, gender='%s'}"
            .formatted(name, age, BigDecimal.valueOf(grade).stripTrailingZeros().toPlainString(), gender);
    }
}
