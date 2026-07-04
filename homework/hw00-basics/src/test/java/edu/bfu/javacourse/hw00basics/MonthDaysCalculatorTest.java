package edu.bfu.javacourse.hw00basics;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MonthDaysCalculatorTest {
    @ParameterizedTest
    @CsvSource({
            "1,31",
            "2,28",
            "4,30",
            "7,31",
            "11,30",
            "12,31"
    })
    void returnsCorrectDayCount(int month, int expectedDays) {
        assertEquals(expectedDays, MonthDaysCalculator.daysInMonth(month));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 13, -4})
    void rejectsMonthsOutsideTheAllowedRange(int month) {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> MonthDaysCalculator.daysInMonth(month)
        );

        assertEquals(
                "Invalid month value '" + month + "'. Expected an integer from 1 to 12.",
                exception.getMessage()
        );
    }
}
