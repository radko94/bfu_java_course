package edu.bfu.javacourse.hw04constructors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Constructor;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class CliParsersTest {
    @Test
    void parseBigDecimalAndBooleanHandleAllSupportedCases() {
        assertEquals(42, CliParsers.parseInt("42", "count"));
        assertEquals(3.5, CliParsers.parseDouble("3.5", "value"));
        assertEquals(new BigDecimal("12.50"), CliParsers.parseBigDecimal("12.50", "amount"));
        assertEquals(false, CliParsers.parseBoolean("false", "isUrgent"));
        assertEquals(true, CliParsers.parseBoolean("TRUE", "isUrgent"));
    }

    @Test
    void parseHelpersRejectInvalidInput() {
        assertThrows(ValidationException.class, () -> CliParsers.parseInt("abc", "count"));
        assertThrows(ValidationException.class, () -> CliParsers.parseDouble("abc", "value"));
        assertThrows(ValidationException.class, () -> CliParsers.parseBigDecimal("abc", "amount"));
        assertThrows(ValidationException.class, () -> CliParsers.parseBoolean("sometimes", "isUrgent"));
    }

    @Test
    void privateConstructorCanBeInvokedReflectively() throws Exception {
        Constructor<CliParsers> constructor = CliParsers.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        CliParsers instance = constructor.newInstance();

        assertEquals(CliParsers.class, instance.getClass());
    }
}
