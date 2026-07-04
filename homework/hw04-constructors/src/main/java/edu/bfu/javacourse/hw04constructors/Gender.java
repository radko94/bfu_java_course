package edu.bfu.javacourse.hw04constructors;

public enum Gender {
    MALE,
    FEMALE,
    OTHER;

    public static Gender fromText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected one of: MALE, FEMALE, OTHER.".formatted(fieldName, value));
        }

        for (Gender gender : values()) {
            if (gender.name().equalsIgnoreCase(value)) {
                return gender;
            }
        }

        throw new ValidationException(
                "Invalid %s value '%s'. Expected one of: MALE, FEMALE, OTHER.".formatted(fieldName, value));
    }
}
