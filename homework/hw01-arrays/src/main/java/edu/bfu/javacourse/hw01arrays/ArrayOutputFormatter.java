package edu.bfu.javacourse.hw01arrays;

import java.util.Map;
import java.util.StringJoiner;

final class ArrayOutputFormatter {
    private ArrayOutputFormatter() {
    }

    static String formatLong(long value) {
        return Long.toString(value);
    }

    static String formatDouble(double value) {
        return Double.toString(value);
    }

    static String formatIntArray(int[] values) {
        StringJoiner joiner = new StringJoiner(",");
        for (int value : values) {
            joiner.add(Integer.toString(value));
        }
        return joiner.toString();
    }

    static String formatStatistics(ArrayStatistics statistics) {
        return "sum=" + formatLong(statistics.sum()) + System.lineSeparator()
                + "product=" + formatLong(statistics.product()) + System.lineSeparator()
                + "average=" + formatDouble(statistics.average());
    }

    static String formatMultiples(MultipleArrays multiples) {
        return "multiplesOf3=" + formatIntArray(multiples.multiplesOfThree()) + System.lineSeparator()
                + "multiplesOf5=" + formatIntArray(multiples.multiplesOfFive());
    }

    static String formatExtrema(ArrayExtrema extrema) {
        return "min=" + extrema.min() + System.lineSeparator()
                + "max=" + extrema.max();
    }

    static String formatOccurrences(Map<Integer, Integer> occurrences) {
        StringBuilder builder = new StringBuilder();
        boolean first = true;
        for (Map.Entry<Integer, Integer> entry : occurrences.entrySet()) {
            if (!first) {
                builder.append(System.lineSeparator());
            }
            builder.append(entry.getKey()).append(" -> ").append(entry.getValue());
            first = false;
        }
        return builder.toString();
    }
}
