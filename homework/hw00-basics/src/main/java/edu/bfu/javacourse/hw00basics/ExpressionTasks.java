package edu.bfu.javacourse.hw00basics;

public final class ExpressionTasks {
    private ExpressionTasks() {
    }

    public static double task01() {
        return Math.pow(2.15, 3.1415927) + Math.pow(3.756, 2.134);
    }

    public static double task02() {
        return Math.pow(3.1415, 3) - Math.pow(2.71828, 2);
    }

    public static double task03() {
        return (Math.pow(2, 2.65) - Math.pow(1.27, 6.75))
                / (Math.pow(-2, 4) - Math.pow(2.7, 3.45));
    }

    public static double task04() {
        return Math.pow(Math.pow(2.18, 2) + Math.pow(3.18, 7.15), 2.138 - 3.1);
    }

    public static double task05() {
        return Math.pow(2, -1) + Math.pow(-3, -1);
    }

    public static boolean task06() {
        return haveEqualSquares(1 + 2 + 3, 4 - 3 - 2);
    }

    public static boolean task07() {
        return 7 % 4 == 6 % 3;
    }

    public static boolean task08() {
        return !(true && false);
    }

    public static boolean task09() {
        return !true && !false;
    }

    static boolean haveEqualSquares(double left, double right) {
        return Math.pow(left, 2) == Math.pow(right, 2);
    }
}
