package edu.bfu.javacourse.hw03classes.task01;

import edu.bfu.javacourse.hw03classes.ValidationException;

public record Rational(int numerator, int denominator) {
    public Rational {
        if (denominator == 0) {
            throw new ValidationException("Invalid denominator value '0'. Expected a non-zero integer.");
        }

        int normalizedNumerator = numerator;
        int normalizedDenominator = denominator;
        if (normalizedDenominator < 0) {
            normalizedNumerator *= -1;
            normalizedDenominator *= -1;
        }

        int gcd = greatestCommonDivisor(Math.abs(normalizedNumerator), normalizedDenominator);
        numerator = normalizedNumerator / gcd;
        denominator = normalizedDenominator / gcd;
    }

    public Rational add(Rational other) {
        return new Rational(
                numerator * other.denominator + other.numerator * denominator,
                denominator * other.denominator
        );
    }

    public Rational subtract(Rational other) {
        return new Rational(
                numerator * other.denominator - other.numerator * denominator,
                denominator * other.denominator
        );
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    private static int greatestCommonDivisor(int left, int right) {
        int a = left;
        int b = right;
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}
