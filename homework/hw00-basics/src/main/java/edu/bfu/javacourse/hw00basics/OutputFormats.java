package edu.bfu.javacourse.hw00basics;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

final class OutputFormats {
    private OutputFormats() {
    }

    static String formatDouble(double value) {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }

    static String formatBoolean(boolean value) {
        return Boolean.toString(value);
    }

    static String formatIntegerList(List<Integer> values) {
        return values.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
    }
}
