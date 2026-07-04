package edu.bfu.javacourse.hw02methods.task10;

import edu.bfu.javacourse.hw02methods.ValidationException;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public final class Series {
    private Series() {
    }

    public static BigInteger series(int n) {
        if (n <= 0) {
            throw new ValidationException(
                    "Invalid n value '" + n + "'. Expected a positive integer."
            );
        }
        return series(n, new HashMap<>());
    }

    private static BigInteger series(int n, Map<Integer, BigInteger> memo) {
        if (n <= 3) {
            return BigInteger.ONE;
        }
        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        BigInteger value = series(n - 1, memo)
                .add(series(n - 2, memo))
                .add(series(n - 3, memo));
        memo.put(n, value);
        return value;
    }
}
