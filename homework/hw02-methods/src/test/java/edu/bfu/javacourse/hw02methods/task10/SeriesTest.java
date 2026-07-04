package edu.bfu.javacourse.hw02methods.task10;

import edu.bfu.javacourse.hw02methods.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SeriesTest {
    @Test
    void returnsBaseCases() {
        assertEquals(BigInteger.ONE, Series.series(1));
        assertEquals(BigInteger.ONE, Series.series(2));
        assertEquals(BigInteger.ONE, Series.series(3));
    }

    @Test
    void recursivelyCalculatesLaterTerms() {
        assertEquals(BigInteger.valueOf(3), Series.series(4));
        assertEquals(BigInteger.valueOf(17), Series.series(7));
        assertEquals(BigInteger.valueOf(105), Series.series(10));
    }

    @Test
    void rejectsNonPositiveIndex() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> Series.series(0)
        );

        assertEquals("Invalid n value '0'. Expected a positive integer.", exception.getMessage());
    }
}
