package edu.bfu.javacourse.hw03classes;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OutputFormatsTest {
    @Test
    void stripsTrailingZerosWithoutScientificNotation() {
        assertEquals("5", OutputFormats.formatDecimal(new BigDecimal("5.000")));
        assertEquals("0.125", OutputFormats.formatDecimal(new BigDecimal("0.1250")));
    }
}
