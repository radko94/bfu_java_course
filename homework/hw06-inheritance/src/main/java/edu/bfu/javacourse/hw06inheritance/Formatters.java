package edu.bfu.javacourse.hw06inheritance;

import java.math.BigDecimal;

public final class Formatters {
    private Formatters() {
    }

    public static String decimal(BigDecimal value) {
        return value.stripTrailingZeros().toPlainString();
    }

    public static String number(double value) {
        return Double.toString(value);
    }
}
