package edu.bfu.javacourse.hw02methods;

import java.math.BigDecimal;

final class OutputFormats {
    private OutputFormats() {
    }

    static String formatDouble(double value) {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }

    static String formatBigDecimal(BigDecimal value) {
        return value.stripTrailingZeros().toPlainString();
    }

    static String formatBoolean(boolean value) {
        return Boolean.toString(value);
    }
}
