package edu.bfu.javacourse.hw05arraylist;

import java.util.ArrayList;

public final class IntegerListParser {

    public ArrayList<Integer> parse(String rawValue, String fieldName) {
        if (rawValue == null) {
            throw new ValidationException("Missing " + fieldName + " value. Provide a comma-separated integer list.");
        }

        String normalized = rawValue.trim();
        if (normalized.startsWith("{") && normalized.endsWith("}")) {
            normalized = normalized.substring(1, normalized.length() - 1).trim();
        }

        ArrayList<Integer> values = new ArrayList<>();
        if (normalized.isEmpty()) {
            return values;
        }

        String[] tokens = normalized.split(",");
        for (String token : tokens) {
            String trimmed = token.trim();
            try {
                values.add(Integer.parseInt(trimmed));
            } catch (NumberFormatException exception) {
                throw new ValidationException(
                    "Invalid " + fieldName + " element '" + trimmed + "'. Expected an integer.",
                    exception
                );
            }
        }

        return values;
    }
}
