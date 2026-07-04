package edu.bfu.javacourse.hw07multilevelinheritance;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationTest {
    @Test
    void acceptsValidInputValues() {
        assertEquals("ok", Validation.requireNonBlank("field", "ok"));
        assertEquals(2, Validation.requirePositive("count", 2));
        assertEquals(0, Validation.requireNonNegative("amount", 0));
        assertEquals("1234567890", Validation.requireEgn("1234567890"));
    }

    @Test
    void validatesTextAndNumericInputs() {
        assertEquals(
                "Invalid field. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> Validation.requireNonBlank("field", " ")).getMessage()
        );
        assertEquals(
                "Invalid field. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> Validation.requireNonBlank("field", null)).getMessage()
        );
        assertEquals(
                "Invalid count value '0'. Expected a positive integer.",
                assertThrows(ValidationException.class, () -> Validation.requirePositive("count", 0)).getMessage()
        );
        assertEquals(
                "Invalid amount value '-1'. Expected zero or a positive integer.",
                assertThrows(ValidationException.class, () -> Validation.requireNonNegative("amount", -1)).getMessage()
        );
    }

    @Test
    void validatesEgn() {
        assertEquals(
                "Invalid holder EGN. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> Validation.requireEgn(" ")).getMessage()
        );
        assertEquals(
                "Invalid holder EGN value '123'. Expected exactly 10 digits.",
                assertThrows(ValidationException.class, () -> Validation.requireEgn("123")).getMessage()
        );
    }
}
