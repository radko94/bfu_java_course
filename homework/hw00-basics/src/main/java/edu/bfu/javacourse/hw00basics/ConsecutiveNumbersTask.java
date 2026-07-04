package edu.bfu.javacourse.hw00basics;

import java.util.ArrayList;
import java.util.List;

public final class ConsecutiveNumbersTask {
    private ConsecutiveNumbersTask() {
    }

    public static List<Integer> numbersInConsecutivePairsWhoseSumAtMost(int limit) {
        if (limit <= 0) {
            throw new ValidationException("Invalid limit value '" + limit + "'. Expected a positive integer.");
        }

        List<Integer> numbers = new ArrayList<>();
        for (int candidate = 1; candidate + (candidate + 1) <= limit; candidate++) {
            numbers.add(candidate);
        }

        if (!numbers.isEmpty()) {
            numbers.add(numbers.getLast() + 1);
        }

        return numbers;
    }
}
