package edu.bfu.javacourse.hw02methods.task07;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TripletTest {
    @Test
    void returnsTrueForPythagoreanTriplet() {
        assertTrue(Triplet.checkP(new BigDecimal("3"), new BigDecimal("4"), new BigDecimal("5")));
    }

    @Test
    void returnsFalseWhenThirdArgumentIsNotTheHypotenusePosition() {
        assertFalse(Triplet.checkP(new BigDecimal("5"), new BigDecimal("3"), new BigDecimal("4")));
    }

    @Test
    void supportsNegativeValuesByUsingTheAssignmentFormulaDirectly() {
        assertTrue(Triplet.checkP(new BigDecimal("-3"), new BigDecimal("4"), new BigDecimal("5")));
    }
}
