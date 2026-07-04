package edu.bfu.javacourse.hw01arrays;

final class IntegerArrayParser {
    private IntegerArrayParser() {
    }

    static int[] parseArray(String fieldName, String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue
                            + "'. Expected a comma-separated list of integers. Provide at least one element."
            );
        }

        String[] parts = rawValue.split(",", -1);
        int[] result = new int[parts.length];

        for (int index = 0; index < parts.length; index++) {
            String part = parts[index].trim();
            if (part.isEmpty()) {
                throw new ValidationException(
                        "Invalid " + fieldName + " value '" + rawValue
                                + "'. Element " + (index + 1)
                                + " is blank. Use comma-separated integers."
                );
            }

            try {
                result[index] = Integer.parseInt(part);
            } catch (NumberFormatException exception) {
                throw new ValidationException(
                        "Invalid " + fieldName + " value '" + rawValue
                                + "'. Element " + (index + 1)
                                + " ('" + part + "') is not a valid integer. Use comma-separated integers.",
                        exception
                );
            }
        }

        return result;
    }

    static int[] parseArrayWithExactLength(String fieldName, String rawValue, int expectedLength) {
        int[] parsed = parseArray(fieldName, rawValue);
        if (parsed.length != expectedLength) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + rawValue
                            + "'. Expected exactly " + expectedLength
                            + " integers. Provide exactly " + expectedLength + " comma-separated integers."
            );
        }
        return parsed;
    }
}
