package edu.bfu.javacourse.hw00basics;

final class CliNumberParser {
    private CliNumberParser() {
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

    static int parsePositiveInteger(String fieldName, String rawValue) {
        int parsed = parseInteger(fieldName, rawValue);
        if (parsed <= 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue + "'. Expected a positive integer."
            );
        }
        return parsed;
    }

    static int parseNegativeInteger(String fieldName, String rawValue) {
        int parsed = parseInteger(fieldName, rawValue);
        if (parsed >= 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue + "'. Expected a negative integer."
            );
        }
        return parsed;
    }

    static int parseMonth(String rawValue) {
        int parsed = parseInteger("month", rawValue);
        if (parsed < 1 || parsed > 12) {
            throw new ValidationException(
                    "Invalid month value '" + rawValue + "'. Expected an integer from 1 to 12."
            );
        }
        return parsed;
    }

    static char parseSymbol(String rawValue) {
        if (rawValue == null || rawValue.isBlank() || rawValue.codePointCount(0, rawValue.length()) != 1) {
            throw new ValidationException(
                    "Invalid symbol value '" + rawValue + "'. Expected a single non-whitespace character."
            );
        }
        return rawValue.charAt(0);
    }
}
