package edu.bfu.javacourse.hw04constructors.task01;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.util.Objects;

public final class Rational {
    private int numerator;
    private int denominator;

    public Rational(int numerator, int denominator) {
        assign(numerator, denominator);
    }

    public Rational(Rational other) {
        this(Objects.requireNonNull(other, "other rational must not be null").numerator, other.denominator);
    }

    public int getNumerator() {
        return numerator;
    }

    public void setNumerator(int numerator) {
        assign(numerator, denominator);
    }

    public int getDenominator() {
        return denominator;
    }

    public void setDenominator(int denominator) {
        assign(numerator, denominator);
    }

    public Rational add(Rational other) {
        Objects.requireNonNull(other, "other rational must not be null");
        return new Rational(
                (numerator * other.denominator) + (other.numerator * denominator),
                denominator * other.denominator);
    }

    public Rational subtract(Rational other) {
        Objects.requireNonNull(other, "other rational must not be null");
        return new Rational(
                (numerator * other.denominator) - (other.numerator * denominator),
                denominator * other.denominator);
    }

    public String format() {
        return numerator + "/" + denominator;
    }

    private void assign(int rawNumerator, int rawDenominator) {
        if (rawDenominator == 0) {
            throw new ValidationException("Invalid denominator value '0'. Expected a non-zero integer.");
        }

        int normalizedNumerator = rawNumerator;
        int normalizedDenominator = rawDenominator;
        if (normalizedDenominator < 0) {
            normalizedNumerator = -normalizedNumerator;
            normalizedDenominator = -normalizedDenominator;
        }

        int divisor = gcd(Math.abs(normalizedNumerator), normalizedDenominator);
        numerator = normalizedNumerator / divisor;
        denominator = normalizedDenominator / divisor;
    }

    private static int gcd(int first, int second) {
        int a = first;
        int b = second;
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}
