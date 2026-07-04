package edu.bfu.javacourse.hw06inheritance;

import java.math.BigDecimal;

public final class Validation {
    private Validation() {
    }

    public static String requireNonBlank(String fieldName, String value) {
        if (value == null || value.isBlank()) {
            throw new ValidationException("Invalid " + fieldName + ". Expected a non-blank value.");
        }
        return value;
    }

    public static int requireNonNegative(String fieldName, int value) {
        if (value < 0) {
            throw new ValidationException("Invalid " + fieldName + " value '" + value + "'. Expected zero or a positive integer.");
        }
        return value;
    }

    public static int requirePositive(String fieldName, int value) {
        if (value <= 0) {
            throw new ValidationException("Invalid " + fieldName + " value '" + value + "'. Expected a positive integer.");
        }
        return value;
    }

    public static double requirePositive(String fieldName, double value) {
        if (!Double.isFinite(value) || value <= 0.0d) {
            throw new ValidationException("Invalid " + fieldName + " value '" + value + "'. Expected a positive number.");
        }
        return value;
    }

    public static BigDecimal requireNonNegative(String fieldName, BigDecimal value) {
        if (value == null || value.signum() < 0) {
            throw new ValidationException("Invalid " + fieldName + ". Expected zero or a positive decimal value.");
        }
        return value;
    }
}
