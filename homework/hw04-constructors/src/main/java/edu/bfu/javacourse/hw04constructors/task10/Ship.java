package edu.bfu.javacourse.hw04constructors.task10;

import edu.bfu.javacourse.hw04constructors.ValidationException;

public final class Ship {
    private final String type;
    private final double weight;
    private final double length;
    private final String cargoType;
    private final String companyName;

    public Ship(String type, double weight, double length, String cargoType, String companyName) {
        this.type = validateText(type, "type");
        this.weight = validatePositiveDouble(weight, "weight");
        this.length = validatePositiveDouble(length, "length");
        this.cargoType = validateText(cargoType, "cargoType");
        this.companyName = validateText(companyName, "companyName");
    }

    public String print() {
        return "Ship[type=%s, weight=%s, length=%s, cargoType=%s, companyName=%s]"
                .formatted(type, weight, length, cargoType, companyName);
    }

    private static String validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a non-blank string.".formatted(fieldName, value));
        }
        return value;
    }

    private static double validatePositiveDouble(double value, String fieldName) {
        if (!Double.isFinite(value) || value <= 0.0d) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a positive finite decimal number.".formatted(fieldName, value));
        }
        return value;
    }
}
