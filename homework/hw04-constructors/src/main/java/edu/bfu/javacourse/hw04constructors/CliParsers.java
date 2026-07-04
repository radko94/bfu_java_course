package edu.bfu.javacourse.hw04constructors;

import java.math.BigDecimal;

final class CliParsers {
    private CliParsers() {
    }

    static int parseInt(String rawValue, String fieldName) {
        try {
            return Integer.parseInt(rawValue);
        } catch (NumberFormatException ex) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected an integer.".formatted(fieldName, rawValue));
        }
    }

    static double parseDouble(String rawValue, String fieldName) {
        try {
            return Double.parseDouble(rawValue);
        } catch (NumberFormatException ex) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a decimal number.".formatted(fieldName, rawValue));
        }
    }

    static BigDecimal parseBigDecimal(String rawValue, String fieldName) {
        try {
            return new BigDecimal(rawValue);
        } catch (NumberFormatException ex) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a decimal number.".formatted(fieldName, rawValue));
        }
    }

    static boolean parseBoolean(String rawValue, String fieldName) {
        if ("true".equalsIgnoreCase(rawValue)) {
            return true;
        }
        if ("false".equalsIgnoreCase(rawValue)) {
            return false;
        }
        throw new ValidationException(
                "Invalid %s value '%s'. Expected true or false.".formatted(fieldName, rawValue));
    }
}
