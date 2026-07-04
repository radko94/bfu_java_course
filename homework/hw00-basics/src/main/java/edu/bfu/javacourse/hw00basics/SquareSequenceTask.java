package edu.bfu.javacourse.hw00basics;

import java.util.ArrayList;
import java.util.List;

public final class SquareSequenceTask {
    private SquareSequenceTask() {
    }

    public static List<Integer> positiveIntegersWithSquareLessThan(int limit) {
        if (limit <= 0) {
            throw new ValidationException("Invalid limit value '" + limit + "'. Expected a positive integer.");
        }

        List<Integer> numbers = new ArrayList<>();
        for (int candidate = 1; candidate * candidate < limit; candidate++) {
            numbers.add(candidate);
        }
        return numbers;
    }
}
