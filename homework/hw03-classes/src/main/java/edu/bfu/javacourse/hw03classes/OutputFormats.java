package edu.bfu.javacourse.hw03classes;

import java.math.BigDecimal;

public final class OutputFormats {
    private OutputFormats() {
    }

    public static String formatDecimal(BigDecimal value) {
        return value.stripTrailingZeros().toPlainString();
    }

    public static String formatDouble(double value) {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }
}
