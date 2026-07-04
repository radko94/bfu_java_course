package edu.bfu.javacourse.hw06inheritance;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FormattersTest {
    @Test
    void formatsDecimalAndDoubleValues() {
        assertEquals("12.5", Formatters.decimal(new BigDecimal("12.50")));
        assertEquals("3.75", Formatters.number(3.75d));
    }
}
