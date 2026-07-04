package edu.bfu.javacourse.hw05arraylist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class IntegerListParserTest {

    private final IntegerListParser parser = new IntegerListParser();

    @Test
    void parsesBraceWrappedAndPlainLists() {
        assertEquals(List.of(1, 2, 3), parser.parse("{1, 2, 3}", "list"));
        assertEquals(List.of(4, 5), parser.parse("4,5", "values"));
    }

    @Test
    void parsesEmptyListInput() {
        assertEquals(List.of(), parser.parse("{}", "list"));
        assertEquals(List.of(), parser.parse("   ", "values"));
    }

    @Test
    void rejectsMissingRawValue() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> parser.parse(null, "list")
        );

        assertEquals("Missing list value. Provide a comma-separated integer list.", exception.getMessage());
    }

    @Test
    void rejectsMalformedElement() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> parser.parse("1,two,3", "list")
        );

        assertEquals("Invalid list element 'two'. Expected an integer.", exception.getMessage());
    }

    @Test
    void rejectsHalfWrappedListInput() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> parser.parse("{1,2", "list")
        );

        assertEquals("Invalid list element '{1'. Expected an integer.", exception.getMessage());
    }
}
