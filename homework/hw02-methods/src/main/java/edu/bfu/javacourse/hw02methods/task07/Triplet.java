package edu.bfu.javacourse.hw02methods.task07;

import java.math.BigDecimal;

public final class Triplet {
    private Triplet() {
    }

    public static boolean checkP(BigDecimal a, BigDecimal b, BigDecimal c) {
        BigDecimal left = c.pow(2);
        BigDecimal right = a.pow(2).add(b.pow(2));
        return left.compareTo(right) == 0;
    }
}
