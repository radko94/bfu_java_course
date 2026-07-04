package edu.bfu.javacourse.hw02methods.task05;

import edu.bfu.javacourse.hw02methods.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderTest {
    @Test
    void calculatesOrderPrice() {
        assertEquals(new BigDecimal("28.00"), Order.calcPrice(
                new BigDecimal("8.50"),
                2,
                new BigDecimal("2.00"),
                3
        ));
    }

    @Test
    void allowsZeroQuantitiesAndPrices() {
        assertEquals(new BigDecimal("5.00"), Order.calcPrice(
                BigDecimal.ZERO,
                0,
                BigDecimal.ZERO,
                0
        ));
    }

    @Test
    void rejectsNegativePizzaPrice() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> Order.calcPrice(new BigDecimal("-1.00"), 1, BigDecimal.ONE, 1)
        );

        assertEquals(
                "Invalid pizza_price value '-1.00'. Expected a non-negative decimal number.",
                exception.getMessage()
        );
    }

    @Test
    void rejectsNegativeDrinkAmount() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> Order.calcPrice(BigDecimal.ONE, 1, BigDecimal.ONE, -1)
        );

        assertEquals(
                "Invalid drinks_amount value '-1'. Expected a non-negative integer.",
                exception.getMessage()
        );
    }
}
