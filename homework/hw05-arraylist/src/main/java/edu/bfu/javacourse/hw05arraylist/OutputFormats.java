package edu.bfu.javacourse.hw05arraylist;

import java.util.List;
import java.util.StringJoiner;

public final class OutputFormats {

    private OutputFormats() {
    }

    public static String formatList(List<?> values) {
        StringJoiner joiner = new StringJoiner(",", "{", "}");
        for (Object value : values) {
            joiner.add(String.valueOf(value));
        }
        return joiner.toString();
    }
}
