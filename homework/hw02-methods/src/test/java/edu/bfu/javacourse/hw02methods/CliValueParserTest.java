package edu.bfu.javacourse.hw02methods;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CliValueParserTest {
    @Test
    void parsesPositiveInteger() {
        assertEquals(7, CliValueParser.parsePositiveInteger("days", "7"));
    }

    @Test
    void rejectsMalformedInteger() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> CliValueParser.parseInteger("days", "seven")
        );

        assertEquals("Invalid days value 'seven'. Expected an integer.", exception.getMessage());
    }

    @Test
    void rejectsNonPositiveInteger() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> CliValueParser.parsePositiveInteger("days", "0")
        );

        assertEquals("Invalid days value '0'. Expected a positive integer.", exception.getMessage());
    }

    @Test
    void parsesNonNegativeInteger() {
        assertEquals(0, CliValueParser.parseNonNegativeInteger("age", "0"));
    }

    @Test
    void rejectsNegativeNonNegativeInteger() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> CliValueParser.parseNonNegativeInteger("age", "-1")
        );

        assertEquals("Invalid age value '-1'. Expected a non-negative integer.", exception.getMessage());
    }

    @Test
    void parsesDecimalArray() {
        assertArrayEquals(
                new BigDecimal[]{
                        new BigDecimal("1"),
                        new BigDecimal("2"),
                        new BigDecimal("3"),
                        new BigDecimal("4"),
                        new BigDecimal("5"),
                        new BigDecimal("6"),
                        new BigDecimal("7"),
                        new BigDecimal("8"),
                        new BigDecimal("9"),
                        new BigDecimal("10")
                },
                CliValueParser.parseTenElementDecimalArray("arr1", "1,2,3,4,5,6,7,8,9,10")
        );
    }

    @Test
    void rejectsDecimalArrayWithWrongLength() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> CliValueParser.parseTenElementDecimalArray("arr1", "1,2,3")
        );

        assertEquals(
                "Invalid arr1 value '1,2,3'. Expected exactly 10 comma-separated numbers.",
                exception.getMessage()
        );
    }

    @Test
    void rejectsDecimalArrayWithEmptyElement() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> CliValueParser.parseTenElementDecimalArray("arr1", "1,2,3,4,5,,7,8,9,10")
        );

        assertEquals(
                "Invalid arr1 value '1,2,3,4,5,,7,8,9,10'. Element 6 is empty. Expected exactly 10 comma-separated numbers.",
                exception.getMessage()
        );
    }

    @Test
    void rejectsInvalidDecimal() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> CliValueParser.parseDecimal("ticket", "abc")
        );

        assertEquals("Invalid ticket value 'abc'. Expected a decimal number.", exception.getMessage());
    }

    @Test
    void parsesNonNegativeDecimal() {
        assertEquals(new BigDecimal("1.25"), CliValueParser.parseNonNegativeDecimal("ticket", "1.25"));
    }
}
