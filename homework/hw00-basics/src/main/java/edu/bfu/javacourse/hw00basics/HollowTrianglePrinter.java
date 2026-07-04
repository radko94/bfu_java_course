package edu.bfu.javacourse.hw00basics;

import java.util.ArrayList;
import java.util.List;

public final class HollowTrianglePrinter {
    private HollowTrianglePrinter() {
    }

    public static String render(int rows, char symbol) {
        if (rows <= 0) {
            throw new ValidationException("Invalid rows value '" + rows + "'. Expected a positive integer.");
        }

        if (rows == 1) {
            return Character.toString(symbol);
        }

        List<String> lines = new ArrayList<>();
        lines.add(Character.toString(symbol));
        for (int row = 2; row < rows; row++) {
            lines.add(symbol + " ".repeat(row - 1) + symbol);
        }
        lines.add(String.valueOf(symbol).repeat(rows));
        return String.join(System.lineSeparator(), lines);
    }
}
