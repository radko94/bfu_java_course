package edu.bfu.javacourse.hw00basics;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CliNumberParserTest {
    @Test
    void parsesValidInputValues() {
        assertEquals(17, CliNumberParser.parsePositiveInteger("n", "17"));
        assertEquals(-7, CliNumberParser.parseNegativeInteger("end", "-7"));
        assertEquals(12, CliNumberParser.parseMonth("12"));
        assertEquals('#', CliNumberParser.parseSymbol("#"));
    }

    @Test
    void rejectsMalformedIntegerInput() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> CliNumberParser.parseInteger("month", "abc")
        );
        assertEquals("Invalid month value 'abc'. Expected an integer.", exception.getMessage());
    }

    @Test
    void rejectsNonPositiveAndNonNegativeInputs() {
        ValidationException positiveException = assertThrows(
                ValidationException.class,
                () -> CliNumberParser.parsePositiveInteger("n", "0")
        );
        ValidationException negativeException = assertThrows(
                ValidationException.class,
                () -> CliNumberParser.parseNegativeInteger("end", "0")
        );

        assertEquals("Invalid n value '0'. Expected a positive integer.", positiveException.getMessage());
        assertEquals("Invalid end value '0'. Expected a negative integer.", negativeException.getMessage());
    }

    @Test
    void rejectsOutOfRangeMonthsAndInvalidSymbols() {
        ValidationException highMonthException = assertThrows(
                ValidationException.class,
                () -> CliNumberParser.parseMonth("13")
        );
        ValidationException lowMonthException = assertThrows(
                ValidationException.class,
                () -> CliNumberParser.parseMonth("0")
        );
        ValidationException multiCharacterSymbolException = assertThrows(
                ValidationException.class,
                () -> CliNumberParser.parseSymbol("ab")
        );
        ValidationException blankSymbolException = assertThrows(
                ValidationException.class,
                () -> CliNumberParser.parseSymbol(" ")
        );
        ValidationException nullSymbolException = assertThrows(
                ValidationException.class,
                () -> CliNumberParser.parseSymbol(null)
        );

        assertEquals(
                "Invalid month value '13'. Expected an integer from 1 to 12.",
                highMonthException.getMessage()
        );
        assertEquals(
                "Invalid month value '0'. Expected an integer from 1 to 12.",
                lowMonthException.getMessage()
        );
        assertEquals(
                "Invalid symbol value 'ab'. Expected a single non-whitespace character.",
                multiCharacterSymbolException.getMessage()
        );
        assertEquals(
                "Invalid symbol value ' '. Expected a single non-whitespace character.",
                blankSymbolException.getMessage()
        );
        assertEquals(
                "Invalid symbol value 'null'. Expected a single non-whitespace character.",
                nullSymbolException.getMessage()
        );
    }
}
