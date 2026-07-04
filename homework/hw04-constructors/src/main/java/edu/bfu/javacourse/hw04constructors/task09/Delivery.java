package edu.bfu.javacourse.hw04constructors.task09;

import edu.bfu.javacourse.hw04constructors.ValidationException;

public final class Delivery {
    private final double packageWeight;
    private final double packagePrice;
    private final boolean urgent;

    public Delivery(double packageWeight, double packagePrice, boolean urgent) {
        this.packageWeight = validatePositive(packageWeight, "packageWeight");
        this.packagePrice = validatePositive(packagePrice, "packagePrice");
        this.urgent = urgent;
    }

    public String print() {
        return "Delivery[packageWeight=%s, packagePrice=%s, isUrgent=%s]"
                .formatted(packageWeight, packagePrice, urgent);
    }

    private static double validatePositive(double value, String fieldName) {
        if (!Double.isFinite(value) || value <= 0.0d) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a positive finite decimal number.".formatted(fieldName, value));
        }
        return value;
    }
}
