package edu.bfu.javacourse.hw03classes;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CliParsersTest {
    @Test
    void parsesValidNumbers() {
        assertEquals(12, CliParsers.parseInteger("hour", "12"));
        assertEquals(3, CliParsers.parsePositiveInteger("year", "3"));
        assertEquals(new BigDecimal("12.50"), CliParsers.parseBigDecimal("amount", "12.50"));
    }

    @Test
    void rejectsInvalidIntegerAndDecimalValues() {
        ValidationException invalidInteger = assertThrows(
                ValidationException.class,
                () -> CliParsers.parseInteger("hour", "abc")
        );
        ValidationException invalidPositive = assertThrows(
                ValidationException.class,
                () -> CliParsers.parsePositiveInteger("year", "0")
        );
        ValidationException invalidDecimal = assertThrows(
                ValidationException.class,
                () -> CliParsers.parseBigDecimal("amount", "x")
        );

        assertEquals("Invalid hour value 'abc'. Expected an integer.", invalidInteger.getMessage());
        assertEquals("Invalid year value '0'. Expected an integer greater than 0.", invalidPositive.getMessage());
        assertEquals("Invalid amount value 'x'. Expected a decimal number.", invalidDecimal.getMessage());
    }
}
