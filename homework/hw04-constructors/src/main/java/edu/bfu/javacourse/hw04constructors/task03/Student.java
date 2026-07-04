package edu.bfu.javacourse.hw04constructors.task03;

import edu.bfu.javacourse.hw04constructors.Gender;
import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.util.Objects;

public final class Student {
    private String firstName;
    private String lastName;
    private double grade;
    private Gender gender;

    public Student(String firstName, String lastName, double grade, Gender gender) {
        this.firstName = validateText(firstName, "firstName");
        this.lastName = validateText(lastName, "lastName");
        this.grade = validateGrade(grade);
        this.gender = Objects.requireNonNull(gender, "gender must not be null");
    }

    public Student(Student other) {
        this(Objects.requireNonNull(other, "other student must not be null").firstName,
                other.lastName,
                other.grade,
                other.gender);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = validateText(firstName, "firstName");
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = validateText(lastName, "lastName");
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = validateGrade(grade);
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = Objects.requireNonNull(gender, "gender must not be null");
    }

    public String format() {
        return "Student[firstName=%s, lastName=%s, grade=%s, gender=%s]"
                .formatted(firstName, lastName, grade, gender);
    }

    private static String validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a non-blank string.".formatted(fieldName, value));
        }
        return value;
    }

    private static double validateGrade(double value) {
        if (!Double.isFinite(value) || value < 2.0d || value > 6.0d) {
            throw new ValidationException(
                    "Invalid grade value '%s'. Expected a finite grade from 2.0 to 6.0.".formatted(value));
        }
        return value;
    }
}
