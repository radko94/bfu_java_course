package edu.bfu.javacourse.hw01arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class IntegerArrayParserTest {
    @Test
    void parsesCommaSeparatedIntegersWithWhitespace() {
        assertArrayEquals(new int[]{4, -2, 0, 15}, IntegerArrayParser.parseArray("elements", "4, -2, 0, 15"));
    }

    @ParameterizedTest
    @CsvSource(value = {
            "''|Invalid elements value ''. Expected a comma-separated list of integers. Provide at least one element.",
            "'   '|Invalid elements value '   '. Expected a comma-separated list of integers. Provide at least one element.",
            "'1,,2'|Invalid elements value '1,,2'. Element 2 is blank. Use comma-separated integers.",
            "'1,two,3'|Invalid elements value '1,two,3'. Element 2 ('two') is not a valid integer. Use comma-separated integers."
    }, delimiter = '|')
    void rejectsInvalidArrayText(String rawValue, String expectedMessage) {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> IntegerArrayParser.parseArray("elements", rawValue)
        );

        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void rejectsNullArrayText() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> IntegerArrayParser.parseArray("elements", null)
        );

        assertEquals(
                "Invalid elements value 'null'. Expected a comma-separated list of integers. Provide at least one element.",
                exception.getMessage()
        );
    }

    @Test
    void parsesArrayWithExactLength() {
        assertArrayEquals(
                new int[]{1, 2, 3},
                IntegerArrayParser.parseArrayWithExactLength("first array", "1,2,3", 3)
        );
    }

    @Test
    void rejectsArrayWithUnexpectedLength() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> IntegerArrayParser.parseArrayWithExactLength("first array", "1,2", 3)
        );

        assertEquals(
                "Invalid first array value '1,2'. Expected exactly 3 integers. Provide exactly 3 comma-separated integers.",
                exception.getMessage()
        );
    }
}
