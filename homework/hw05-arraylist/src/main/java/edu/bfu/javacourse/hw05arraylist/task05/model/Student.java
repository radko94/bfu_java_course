package edu.bfu.javacourse.hw05arraylist.task05.model;

import edu.bfu.javacourse.hw05arraylist.ValidationException;
import java.math.BigDecimal;

public record Student(String names, int age, double grade, String gender) {

    public Student {
        if (names == null || names.isBlank()) {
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

    public String showStudent() {
        return "Student{name='%s', age=%d, grade=%s, gender='%s'}"
            .formatted(names, age, BigDecimal.valueOf(grade).stripTrailingZeros().toPlainString(), gender);
    }
}
