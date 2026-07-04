package edu.bfu.javacourse.hw04constructors.task01;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class RationalTest {
    @Test
    void constructorNormalizesFractionAndGettersExposeFields() {
        Rational rational = new Rational(2, 4);

        assertAll(
                () -> assertEquals(1, rational.getNumerator()),
                () -> assertEquals(2, rational.getDenominator()),
                () -> assertEquals("1/2", rational.format()));
    }

    @Test
    void copyConstructorCreatesIndependentCopy() {
        Rational original = new Rational(1, 2);
        Rational copy = new Rational(original);

        original.setNumerator(3);
        original.setDenominator(4);

        assertAll(
                () -> assertEquals(1, copy.getNumerator()),
                () -> assertEquals(2, copy.getDenominator()));
    }

    @Test
    void settersUpdateValuesAndKeepNormalizedForm() {
        Rational rational = new Rational(3, 9);

        rational.setNumerator(4);
        rational.setDenominator(-8);

        assertAll(
                () -> assertEquals(-1, rational.getNumerator()),
                () -> assertEquals(2, rational.getDenominator()));
    }

    @Test
    void arithmeticMethodsReturnNewRationals() {
        Rational first = new Rational(1, 2);
        Rational second = new Rational(1, 3);

        assertAll(
                () -> assertEquals("5/6", first.add(second).format()),
                () -> assertEquals("1/6", first.subtract(second).format()));
    }

    @Test
    void rejectsZeroDenominatorAndNullUsage() {
        Rational rational = new Rational(1, 2);
        Rational zeroNumerator = new Rational(0, -5);

        assertAll(
                () -> assertEquals("0/1", zeroNumerator.format()),
                () -> assertThrows(ValidationException.class, () -> new Rational(1, 0)),
                () -> assertThrows(ValidationException.class, () -> rational.setDenominator(0)),
                () -> assertThrows(NullPointerException.class, () -> new Rational((Rational) null)),
                () -> assertThrows(NullPointerException.class, () -> rational.add(null)),
                () -> assertThrows(NullPointerException.class, () -> rational.subtract(null)));
    }
}
