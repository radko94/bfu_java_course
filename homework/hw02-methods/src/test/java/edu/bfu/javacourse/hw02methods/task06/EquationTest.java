package edu.bfu.javacourse.hw02methods.task06;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EquationTest {
    @Test
    void formatsEquationWithPositiveCoefficients() {
        assertEquals("x^2 - 7x + 12 = 0", Equation.makeEquation(new BigDecimal("3"), new BigDecimal("4")));
    }

    @Test
    void omitsZeroXTerm() {
        assertEquals("x^2 - 1 = 0", Equation.makeEquation(new BigDecimal("1"), new BigDecimal("-1")));
    }

    @Test
    void omitsZeroConstantTerm() {
        assertEquals("x^2 - 2x = 0", Equation.makeEquation(BigDecimal.ZERO, new BigDecimal("2")));
    }

    @Test
    void handlesUnitXCoefficientAndZeroPolynomialTail() {
        assertEquals("x^2 + x = 0", Equation.makeEquation(BigDecimal.ZERO, new BigDecimal("-1")));
        assertEquals("x^2 = 0", Equation.makeEquation(BigDecimal.ZERO, BigDecimal.ZERO));
    }
}
