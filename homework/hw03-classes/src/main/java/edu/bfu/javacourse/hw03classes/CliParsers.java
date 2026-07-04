package edu.bfu.javacourse.hw03classes;

import java.math.BigDecimal;

public final class CliParsers {
    private CliParsers() {
    }

    public static int parseInteger(String fieldName, String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new ValidationException("Invalid " + fieldName + " value '" + value + "'. Expected an integer.");
        }
    }

    public static int parsePositiveInteger(String fieldName, String value) {
        int parsed = parseInteger(fieldName, value);
        if (parsed <= 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + value + "'. Expected an integer greater than 0."
            );
        }
        return parsed;
    }

    public static BigDecimal parseBigDecimal(String fieldName, String value) {
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException exception) {
            throw new ValidationException("Invalid " + fieldName + " value '" + value + "'. Expected a decimal number.");
        }
    }
}
