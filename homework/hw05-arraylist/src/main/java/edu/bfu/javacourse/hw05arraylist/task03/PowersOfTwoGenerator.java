package edu.bfu.javacourse.hw05arraylist.task03;

import edu.bfu.javacourse.hw05arraylist.ValidationException;
import java.math.BigInteger;
import java.util.ArrayList;

public final class PowersOfTwoGenerator {

    public ArrayList<BigInteger> generate(int n) {
        if (n < 0) {
            throw new ValidationException("Invalid exponent value '" + n + "'. Expected a non-negative integer.");
        }

        ArrayList<BigInteger> values = new ArrayList<>(n + 1);
        BigInteger current = BigInteger.ONE;
        for (int exponent = 0; exponent <= n; exponent++) {
            values.add(current);
            current = current.shiftLeft(1);
        }
        return values;
    }
}
