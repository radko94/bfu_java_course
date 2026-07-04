package edu.bfu.javacourse.hw02methods;

import java.math.BigDecimal;

final class CliValueParser {
    private CliValueParser() {
    }

    static int parsePositiveInteger(String fieldName, String rawValue) {
        int parsed = parseInteger(fieldName, rawValue);
        if (parsed <= 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue + "'. Expected a positive integer."
            );
        }
        return parsed;
    }

    static int parseNonNegativeInteger(String fieldName, String rawValue) {
        int parsed = parseInteger(fieldName, rawValue);
        if (parsed < 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue + "'. Expected a non-negative integer."
            );
        }
        return parsed;
    }

    static int parseInteger(String fieldName, String rawValue) {
        try {
            return Integer.parseInt(rawValue);
        } catch (NumberFormatException exception) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue + "'. Expected an integer.",
                    exception
            );
        }
    }

    static double parseDouble(String fieldName, String rawValue) {
        try {
            return Double.parseDouble(rawValue);
        } catch (NumberFormatException exception) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue + "'. Expected a decimal number.",
                    exception
            );
        }
    }

    static BigDecimal parseDecimal(String fieldName, String rawValue) {
        try {
            return new BigDecimal(rawValue);
        } catch (NumberFormatException exception) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue + "'. Expected a decimal number.",
                    exception
            );
        }
    }

    static BigDecimal parseNonNegativeDecimal(String fieldName, String rawValue) {
        BigDecimal parsed = parseDecimal(fieldName, rawValue);
        if (parsed.signum() < 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue + "'. Expected a non-negative decimal number."
            );
        }
        return parsed;
    }

    static BigDecimal[] parseTenElementDecimalArray(String fieldName, String rawValue) {
        String[] parts = rawValue.split(",", -1);
        if (parts.length != 10) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue + "'. Expected exactly 10 comma-separated numbers."
            );
        }

        BigDecimal[] values = new BigDecimal[parts.length];
        for (int index = 0; index < parts.length; index++) {
            String token = parts[index].trim();
            if (token.isEmpty()) {
                throw new ValidationException(
                        "Invalid " + fieldName + " value '" + rawValue + "'. Element "
                                + (index + 1)
                                + " is empty. Expected exactly 10 comma-separated numbers."
                );
            }
            values[index] = parseDecimal(fieldName + "[" + index + "]", token);
        }
        return values;
    }
}
