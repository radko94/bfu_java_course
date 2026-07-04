package edu.bfu.javacourse.hw07multilevelinheritance;

public final class Validation {
    private Validation() {
    }

    public static String requireNonBlank(String fieldName, String value) {
        if (value == null || value.isBlank()) {
            throw new ValidationException("Invalid " + fieldName + ". Expected a non-blank value.");
        }
        return value;
    }

    public static int requirePositive(String fieldName, int value) {
        if (value <= 0) {
            throw new ValidationException("Invalid " + fieldName + " value '" + value + "'. Expected a positive integer.");
        }
        return value;
    }

    public static int requireNonNegative(String fieldName, int value) {
        if (value < 0) {
            throw new ValidationException("Invalid " + fieldName + " value '" + value + "'. Expected zero or a positive integer.");
        }
        return value;
    }

    public static String requireEgn(String value) {
        requireNonBlank("holder EGN", value);
        if (!value.matches("\\d{10}")) {
            throw new ValidationException("Invalid holder EGN value '" + value + "'. Expected exactly 10 digits.");
        }
        return value;
    }
}
