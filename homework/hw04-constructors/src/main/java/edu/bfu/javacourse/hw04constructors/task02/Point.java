package edu.bfu.javacourse.hw04constructors.task02;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.util.Objects;

public final class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = validateCoordinate(x, "x");
        this.y = validateCoordinate(y, "y");
    }

    public Point(Point other) {
        this(Objects.requireNonNull(other, "other point must not be null").x, other.y);
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = validateCoordinate(x, "x");
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = validateCoordinate(y, "y");
    }

    public double distanceTo(Point other) {
        Objects.requireNonNull(other, "other point must not be null");
        double deltaX = x - other.x;
        double deltaY = y - other.y;
        return Math.sqrt((deltaX * deltaX) + (deltaY * deltaY));
    }

    private static double validateCoordinate(double value, String fieldName) {
        if (!Double.isFinite(value)) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a finite decimal number.".formatted(fieldName, value));
        }
        return value;
    }
}
