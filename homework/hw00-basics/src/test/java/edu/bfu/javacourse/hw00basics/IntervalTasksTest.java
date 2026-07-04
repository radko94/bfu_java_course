package edu.bfu.javacourse.hw00basics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class IntervalTasksTest {
    @ParameterizedTest
    @CsvSource({
            "-1,0",
            "-7,1",
            "-14,2",
            "-15,2",
            "-28,4"
    })
    void countsDivisibleBySevenValuesInTheDescendingInterval(int end, int expectedCount) {
        assertEquals(expectedCount, DivisibleBySevenCounter.countFromMinusOneTo(end));
    }

    @ParameterizedTest
    @CsvSource({
            "1,''",
            "2,1",
            "10,'1,2,3'",
            "26,'1,2,3,4,5'"
    })
    void printsPositiveIntegersWhoseSquareIsBelowTheLimit(int limit, String expectedJoinedValues) {
        assertEquals(
                expectedJoinedValues,
                OutputFormats.formatIntegerList(SquareSequenceTask.positiveIntegersWithSquareLessThan(limit))
        );
    }

    @ParameterizedTest
    @CsvSource({
            "1,''",
            "2,''",
            "3,'1,2'",
            "17,'1,2,3,4,5,6,7,8,9'",
            "18,'1,2,3,4,5,6,7,8,9'"
    })
    void printsNumbersThatParticipateInConsecutivePairsWhoseSumFitsTheLimit(int limit, String expectedJoinedValues) {
        assertEquals(
                expectedJoinedValues,
                OutputFormats.formatIntegerList(ConsecutiveNumbersTask.numbersInConsecutivePairsWhoseSumAtMost(limit))
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 5})
    void divisibleBySevenCounterRejectsNonNegativeEnds(int end) {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> DivisibleBySevenCounter.countFromMinusOneTo(end)
        );
        assertEquals("Invalid end value '" + end + "'. Expected a negative integer.", exception.getMessage());
    }

    @Test
    void squareSequenceRejectsNonPositiveLimits() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> SquareSequenceTask.positiveIntegersWithSquareLessThan(0)
        );
        assertEquals("Invalid limit value '0'. Expected a positive integer.", exception.getMessage());
    }

    @Test
    void consecutiveNumbersRejectNonPositiveLimits() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> ConsecutiveNumbersTask.numbersInConsecutivePairsWhoseSumAtMost(-1)
        );
        assertEquals("Invalid limit value '-1'. Expected a positive integer.", exception.getMessage());
    }

    @Test
    void outputFormattingUsesCommaSeparatedListsWithoutSpaces() {
        assertEquals("1,2,3", OutputFormats.formatIntegerList(List.of(1, 2, 3)));
    }
}
