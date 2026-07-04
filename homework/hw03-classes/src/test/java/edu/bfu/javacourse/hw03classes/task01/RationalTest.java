package edu.bfu.javacourse.hw03classes.task01;

import edu.bfu.javacourse.hw03classes.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RationalTest {
    @Test
    void normalizesFractionsAndSigns() {
        assertEquals(new Rational(1, 2), new Rational(2, 4));
        assertEquals(new Rational(-1, 2), new Rational(3, -6));
        assertEquals("0/1", new Rational(0, 7).toString());
    }

    @Test
    void supportsAdditionAndSubtraction() {
        Rational first = new Rational(3, 4);
        Rational second = new Rational(1, 6);

        assertEquals(new Rational(11, 12), first.add(second));
        assertEquals(new Rational(7, 12), first.subtract(second));
    }

    @Test
    void rejectsZeroDenominator() {
        ValidationException exception = assertThrows(ValidationException.class, () -> new Rational(1, 0));

        assertEquals("Invalid denominator value '0'. Expected a non-zero integer.", exception.getMessage());
    }
}
