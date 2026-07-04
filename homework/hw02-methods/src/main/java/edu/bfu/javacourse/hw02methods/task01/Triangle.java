package edu.bfu.javacourse.hw02methods.task01;

public final class Triangle {
    private Triangle() {
    }

    public static double area(double a, double h) {
        if (a < 0 || h < 0) {
            return -1;
        }
        return (a * h) / 2.0;
    }
}
