package edu.bfu.javacourse.hw02methods.task08;

import edu.bfu.javacourse.hw02methods.ValidationException;

import java.math.BigDecimal;

public final class Average {
    private Average() {
    }

    public static boolean checkAverage(BigDecimal[] arr1, BigDecimal[] arr2) {
        validateLength("arr1", arr1);
        validateLength("arr2", arr2);
        return sum(arr1).compareTo(sum(arr2)) == 0;
    }

    private static BigDecimal sum(BigDecimal[] values) {
        BigDecimal result = BigDecimal.ZERO;
        for (BigDecimal value : values) {
            result = result.add(value);
        }
        return result;
    }

    private static void validateLength(String fieldName, BigDecimal[] values) {
        if (values.length != 10) {
            throw new ValidationException(
                    "Invalid " + fieldName + " length '" + values.length + "'. Expected exactly 10 elements."
            );
        }
    }
}
