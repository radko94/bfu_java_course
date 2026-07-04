package edu.bfu.javacourse.hw01arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArrayTasksTest {
    @Test
    void computesStatistics() {
        ArrayStatistics statistics = ArrayTasks.statistics(new int[]{2, 3, 4});

        assertEquals(9, statistics.sum());
        assertEquals(24, statistics.product());
        assertEquals(3.0, statistics.average());
    }

    @Test
    void reversesArrayWithoutMutatingTheOriginal() {
        int[] original = {1, 2, 3, 4};

        int[] reversed = ArrayTasks.reverse(original);

        assertArrayEquals(new int[]{4, 3, 2, 1}, reversed);
        assertArrayEquals(new int[]{1, 2, 3, 4}, original);
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', nullValues = "EMPTY", value = {
            "2,3,4,5,6|2,4,6",
            "-4,-2,0,7|EMPTY",
            "1|EMPTY"
    })
    void keepsOnlyPositiveEvenElements(String rawInput, String rawExpected) {
        int[] input = IntegerArrayParser.parseArray("elements", rawInput);
        int[] expected = rawExpected == null ? new int[0] : IntegerArrayParser.parseArray("elements", rawExpected);

        assertArrayEquals(expected, ArrayTasks.positiveEvenElements(input));
    }

    @Test
    void separatesMultiplesOfThreeAndFive() {
        MultipleArrays multiples = ArrayTasks.multiplesOfThreeAndFive(new int[]{3, 5, 6, 10, 15, 7});

        assertArrayEquals(new int[]{3, 6, 15}, multiples.multiplesOfThree());
        assertArrayEquals(new int[]{5, 10, 15}, multiples.multiplesOfFive());
    }

    @Test
    void countsOccurrencesInEncounterOrder() {
        Map<Integer, Integer> occurrences = ArrayTasks.occurrenceCounts(new int[]{4, 4, 1, 4, 1, -2});

        assertEquals(Map.of(4, 3, 1, 2, -2, 1), occurrences);
        assertEquals("[4, 1, -2]", occurrences.keySet().toString());
    }

    @Test
    void findsMinimumAndMaximum() {
        ArrayExtrema extrema = ArrayTasks.extrema(new int[]{8, -4, 15, 0, 3});

        assertEquals(-4, extrema.min());
        assertEquals(15, extrema.max());
    }

    @Test
    void buildsPairwiseSumsForSameLengthArrays() {
        assertArrayEquals(
                new int[]{11, 11, 11},
                ArrayTasks.pairwiseSums(new int[]{1, 2, 3}, new int[]{10, 9, 8})
        );
    }

    @Test
    void rejectsPairwiseSumsForDifferentLengthArrays() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> ArrayTasks.pairwiseSums(new int[]{1, 2, 3}, new int[]{4, 5})
        );

        assertEquals(
                "Cannot build pairwise sums from arrays with different lengths: 3 and 2.",
                exception.getMessage()
        );
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "2,3,4,5,17|4",
            "-3,-2,-1,0,1|0",
            "2,2,9,11,13|4"
    })
    void countsPrimeNumbers(String rawInput, int expectedCount) {
        assertEquals(
                expectedCount,
                ArrayTasks.countPrimeNumbers(IntegerArrayParser.parseArray("elements", rawInput))
        );
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "1,2,3,4|1,0,3,0",
            "2,4,6|0,0,0",
            "-3,-2,-1,0|-3,0,-1,0"
    })
    void replacesEvenNumbersWithZero(String rawInput, String rawExpected) {
        assertArrayEquals(
                IntegerArrayParser.parseArray("expected", rawExpected),
                ArrayTasks.replaceEvenNumbersWithZero(IntegerArrayParser.parseArray("elements", rawInput))
        );
    }

    @Test
    void buildsAdjacentPairSumsForEvenLengthArrays() {
        assertArrayEquals(
                new int[]{3, 7, 11, 15, 19},
                ArrayTasks.adjacentPairSums(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10})
        );
    }

    @Test
    void rejectsAdjacentPairSumsForOddLengthArrays() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> ArrayTasks.adjacentPairSums(new int[]{1, 2, 3})
        );

        assertEquals(
                "Cannot build adjacent pair sums from an array with odd length: 3.",
                exception.getMessage()
        );
    }

    @ParameterizedTest
    @CsvSource({
            "-1,false",
            "0,false",
            "1,false",
            "2,true",
            "3,true",
            "4,false",
            "9,false",
            "17,true"
    })
    void checksPrimalityAcrossBoundaryCases(int value, boolean expectedPrime) {
        assertEquals(expectedPrime, ArrayTasks.isPrime(value));
    }
}
