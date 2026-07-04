package edu.bfu.javacourse.hw02methods.task06;

import java.math.BigDecimal;

public final class Equation {
    private Equation() {
    }

    public static String makeEquation(BigDecimal p, BigDecimal q) {
        BigDecimal xCoefficient = p.add(q).negate();
        BigDecimal constant = p.multiply(q);

        StringBuilder builder = new StringBuilder("x^2");
        appendXTerm(builder, xCoefficient);
        appendConstantTerm(builder, constant);
        builder.append(" = 0");
        return builder.toString();
    }

    private static void appendXTerm(StringBuilder builder, BigDecimal coefficient) {
        if (coefficient.signum() == 0) {
            return;
        }

        builder.append(coefficient.signum() > 0 ? " + " : " - ");
        BigDecimal absoluteValue = coefficient.abs();
        if (absoluteValue.compareTo(BigDecimal.ONE) != 0) {
            builder.append(format(absoluteValue));
        }
        builder.append("x");
    }

    private static void appendConstantTerm(StringBuilder builder, BigDecimal constant) {
        if (constant.signum() == 0) {
            return;
        }

        builder.append(constant.signum() > 0 ? " + " : " - ");
        builder.append(format(constant.abs()));
    }

    private static String format(BigDecimal value) {
        return value.stripTrailingZeros().toPlainString();
    }
}
