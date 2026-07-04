package edu.bfu.javacourse.hw05arraylist.task02;

import edu.bfu.javacourse.hw05arraylist.ValidationException;
import java.util.ArrayList;

public final class QuadraticFormulaListGenerator {

    public ArrayList<Long> generate(int n) {
        if (n < 0) {
            throw new ValidationException("Invalid n value '" + n + "'. Expected a non-negative integer.");
        }

        ArrayList<Long> values = new ArrayList<>(n + 1);
        for (int x = 0; x <= n; x++) {
            values.add(-(long) x * x + 3L * x - 2L);
        }
        return values;
    }
}
