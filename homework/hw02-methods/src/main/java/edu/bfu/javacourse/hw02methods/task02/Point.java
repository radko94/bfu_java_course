package edu.bfu.javacourse.hw02methods.task02;

public final class Point {
    private Point() {
    }

    public static double distance(double x1, double y1, double x2, double y2) {
        double deltaX = x2 - x1;
        double deltaY = y2 - y1;
        return Math.sqrt((deltaX * deltaX) + (deltaY * deltaY));
    }
}
