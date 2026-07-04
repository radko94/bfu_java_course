package edu.bfu.javacourse.hw03classes.task02;

public record CoordinatePoint(double x, double y) {
    public double distanceTo(CoordinatePoint other) {
        double deltaX = x - other.x();
        double deltaY = y - other.y();
        return Math.hypot(deltaX, deltaY);
    }

    public String formatForPrint() {
        return "Point[x=%s, y=%s]".formatted(x, y);
    }
}
