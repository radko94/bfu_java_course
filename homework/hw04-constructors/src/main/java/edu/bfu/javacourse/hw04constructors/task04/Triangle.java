package edu.bfu.javacourse.hw04constructors.task04;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.util.Objects;

public final class Triangle {
    private double a;
    private double b;
    private double c;

    public Triangle(double a, double b, double c) {
        updateSides(a, b, c);
    }

    public Triangle(Triangle other) {
        this(Objects.requireNonNull(other, "other triangle must not be null").a, other.b, other.c);
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        updateSides(a, b, c);
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        updateSides(a, b, c);
    }

    public double getC() {
        return c;
    }

    public void setC(double c) {
        updateSides(a, b, c);
    }

    public double perimeter() {
        return a + b + c;
    }

    public double area() {
        double semiPerimeter = perimeter() / 2.0;
        return Math.sqrt(semiPerimeter
                * (semiPerimeter - a)
                * (semiPerimeter - b)
                * (semiPerimeter - c));
    }

    public String format() {
        return "Triangle[a=%s, b=%s, c=%s, perimeter=%s, area=%s]"
                .formatted(a, b, c, perimeter(), area());
    }

    private void updateSides(double newA, double newB, double newC) {
        validateSide(newA, "a");
        validateSide(newB, "b");
        validateSide(newC, "c");
        if (newA + newB <= newC || newA + newC <= newB || newB + newC <= newA) {
            throw new ValidationException(
                    "Invalid triangle sides [%s, %s, %s]. Expected positive sides that satisfy the triangle inequality."
                            .formatted(newA, newB, newC));
        }
        this.a = newA;
        this.b = newB;
        this.c = newC;
    }

    private static void validateSide(double side, String fieldName) {
        if (!Double.isFinite(side) || side <= 0.0d) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a positive finite decimal number.".formatted(fieldName, side));
        }
    }
}
