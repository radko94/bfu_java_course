package edu.bfu.javacourse.hw03classes.task04;

import edu.bfu.javacourse.hw03classes.OutputFormats;
import edu.bfu.javacourse.hw03classes.ValidationException;

public record Triangle(double a, double b, double c, double alpha, double beta, double gamma) {
    public static Triangle fromSides(double a, double b, double c) {
        validatePositive("a", a);
        validatePositive("b", b);
        validatePositive("c", c);
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new ValidationException(
                    "Invalid triangle sides '%s, %s, %s'. Expected three positive lengths that satisfy the triangle inequality."
                            .formatted(OutputFormats.formatDouble(a), OutputFormats.formatDouble(b), OutputFormats.formatDouble(c))
            );
        }

        double alpha = calculateAngleDegrees(b, c, a);
        double beta = calculateAngleDegrees(a, c, b);
        double gamma = calculateAngleDegrees(a, b, c);
        return new Triangle(a, b, c, alpha, beta, gamma);
    }

    public String formatForPrint() {
        return "Triangle[a=%s, b=%s, c=%s, alpha=%s, beta=%s, gamma=%s]".formatted(
                OutputFormats.formatDouble(a),
                OutputFormats.formatDouble(b),
                OutputFormats.formatDouble(c),
                OutputFormats.formatDouble(alpha),
                OutputFormats.formatDouble(beta),
                OutputFormats.formatDouble(gamma)
        );
    }

    private static double calculateAngleDegrees(double side1, double side2, double oppositeSide) {
        double cosine = (side1 * side1 + side2 * side2 - oppositeSide * oppositeSide) / (2 * side1 * side2);
        return Math.toDegrees(Math.acos(cosine));
    }

    private static void validatePositive(String fieldName, double value) {
        if (value <= 0.0) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a decimal number greater than 0."
                            .formatted(fieldName, OutputFormats.formatDouble(value))
            );
        }
    }
}
