package edu.bfu.javacourse.hw02methods.task04;

import edu.bfu.javacourse.hw02methods.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TripTest {
    @Test
    void calculatesTripPrice() {
        assertEquals(new BigDecimal("500.50"), Trip.calcPrice(4, 2, new BigDecimal("50.25")));
    }

    @Test
    void rejectsInvalidDays() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> Trip.calcPrice(0, 1, BigDecimal.ZERO)
        );

        assertEquals("Invalid days value '0'. Expected a positive integer.", exception.getMessage());
    }

    @Test
    void rejectsInvalidBeds() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> Trip.calcPrice(1, -1, BigDecimal.ZERO)
        );

        assertEquals("Invalid beds value '-1'. Expected a positive integer.", exception.getMessage());
    }

    @Test
    void rejectsNegativeTicket() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> Trip.calcPrice(1, 1, new BigDecimal("-0.01"))
        );

        assertEquals(
                "Invalid ticket value '-0.01'. Expected a non-negative decimal number.",
                exception.getMessage()
        );
    }
}
