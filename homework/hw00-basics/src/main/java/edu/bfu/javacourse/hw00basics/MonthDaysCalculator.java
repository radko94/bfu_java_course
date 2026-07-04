package edu.bfu.javacourse.hw00basics;

public final class MonthDaysCalculator {
    private MonthDaysCalculator() {
    }

    public static int daysInMonth(int month) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> 28;
            default -> throw new ValidationException(
                    "Invalid month value '" + month + "'. Expected an integer from 1 to 12."
            );
        };
    }
}
