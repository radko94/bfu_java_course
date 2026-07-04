package edu.bfu.javacourse.hw00basics;

public final class SeriesTasks {
    private SeriesTasks() {
    }

    public static double sumTask11(int n) {
        validatePositiveN(n);
        double sum = 0.0;
        for (int i = 1; i <= n; i++) {
            sum += (Math.pow(i, 2) - 1) / (Math.pow(i, 2) + 1);
        }
        return sum;
    }

    public static double productTask12(int n) {
        validatePositiveN(n);
        double product = 1.0;
        for (int i = 1; i <= n; i++) {
            product *= (double) (i - 1) / (i + 1);
        }
        return product;
    }

    private static void validatePositiveN(int n) {
        if (n <= 0) {
            throw new ValidationException("Invalid n value '" + n + "'. Expected a positive integer.");
        }
    }
}
