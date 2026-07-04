package edu.bfu.javacourse.hw06inheritance;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationTest {
    @Test
    void acceptsValidInputs() {
        assertEquals("name", Validation.requireNonBlank("name", "name"));
        assertEquals(0, Validation.requireNonNegative("count", 0));
        assertEquals(4, Validation.requirePositive("years", 4));
        assertEquals(2.5d, Validation.requirePositive("radius", 2.5d));
        assertEquals(BigDecimal.ZERO, Validation.requireNonNegative("salary", BigDecimal.ZERO));
    }

    @Test
    void rejectsBlankTextValues() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> Validation.requireNonBlank("name", " ")
        );

        assertEquals("Invalid name. Expected a non-blank value.", exception.getMessage());
        assertEquals(
                "Invalid name. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> Validation.requireNonBlank("name", null)).getMessage()
        );
    }

    @Test
    void rejectsInvalidNumbers() {
        assertEquals(
                "Invalid count value '-1'. Expected zero or a positive integer.",
                assertThrows(ValidationException.class, () -> Validation.requireNonNegative("count", -1)).getMessage()
        );
        assertEquals(
                "Invalid years value '0'. Expected a positive integer.",
                assertThrows(ValidationException.class, () -> Validation.requirePositive("years", 0)).getMessage()
        );
        assertEquals(
                "Invalid radius value '0.0'. Expected a positive number.",
                assertThrows(ValidationException.class, () -> Validation.requirePositive("radius", 0.0d)).getMessage()
        );
        assertEquals(
                "Invalid salary. Expected zero or a positive decimal value.",
                assertThrows(ValidationException.class, () -> Validation.requireNonNegative("salary", new BigDecimal("-1"))).getMessage()
        );
        assertEquals(
                "Invalid radius value 'Infinity'. Expected a positive number.",
                assertThrows(ValidationException.class, () -> Validation.requirePositive("radius", Double.POSITIVE_INFINITY)).getMessage()
        );
        assertEquals(
                "Invalid salary. Expected zero or a positive decimal value.",
                assertThrows(ValidationException.class, () -> Validation.requireNonNegative("salary", null)).getMessage()
        );
    }
}
