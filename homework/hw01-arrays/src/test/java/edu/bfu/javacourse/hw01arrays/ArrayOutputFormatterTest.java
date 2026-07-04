package edu.bfu.javacourse.hw01arrays;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArrayOutputFormatterTest {
    @Test
    void formatsScalarNumbers() {
        assertEquals("42", ArrayOutputFormatter.formatLong(42));
        assertEquals("2.5", ArrayOutputFormatter.formatDouble(2.5));
    }

    @Test
    void formatsIntegerArraysAsCommaSeparatedValues() {
        assertEquals("5,-1,0,8", ArrayOutputFormatter.formatIntArray(new int[]{5, -1, 0, 8}));
        assertEquals("", ArrayOutputFormatter.formatIntArray(new int[0]));
    }

    @Test
    void formatsStatisticsAsLabeledLines() {
        assertEquals(
                "sum=10" + System.lineSeparator()
                        + "product=24" + System.lineSeparator()
                        + "average=2.5",
                ArrayOutputFormatter.formatStatistics(new ArrayStatistics(10, 24, 2.5))
        );
    }

    @Test
    void formatsSeparatedMultiplesAsLabeledLines() {
        assertEquals(
                "multiplesOf3=3,6,15" + System.lineSeparator()
                        + "multiplesOf5=5,10,15",
                ArrayOutputFormatter.formatMultiples(
                        new MultipleArrays(new int[]{3, 6, 15}, new int[]{5, 10, 15})
                )
        );
    }

    @Test
    void formatsExtremaAsLabeledLines() {
        assertEquals(
                "min=-4" + System.lineSeparator()
                        + "max=11",
                ArrayOutputFormatter.formatExtrema(new ArrayExtrema(-4, 11))
        );
    }

    @Test
    void formatsOccurrencesOnSeparateLinesInEncounterOrder() {
        Map<Integer, Integer> occurrences = new LinkedHashMap<>();
        occurrences.put(4, 3);
        occurrences.put(-1, 1);
        occurrences.put(9, 2);

        assertEquals(
                "4 -> 3" + System.lineSeparator()
                        + "-1 -> 1" + System.lineSeparator()
                        + "9 -> 2",
                ArrayOutputFormatter.formatOccurrences(occurrences)
        );
    }
}
