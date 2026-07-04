package edu.bfu.javacourse.hw04constructors.task09;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class DeliveryTest {
    @Test
    void printReturnsAllFields() {
        Delivery delivery = new Delivery(2.5, 14.99, true);

        assertEquals("Delivery[packageWeight=2.5, packagePrice=14.99, isUrgent=true]", delivery.print());
    }

    @Test
    void constructorRejectsInvalidValues() {
        assertThrows(ValidationException.class, () -> new Delivery(0.0, 10.0, true));
        assertThrows(ValidationException.class, () -> new Delivery(1.0, -1.0, false));
        assertThrows(ValidationException.class, () -> new Delivery(Double.NaN, 1.0, false));
    }
}
