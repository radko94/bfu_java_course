package edu.bfu.javacourse.hw00basics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SeriesTasksTest {
    @ParameterizedTest
    @CsvSource({
            "1,0.0",
            "2,0.6",
            "3,1.4",
            "5,3.205429864253394"
    })
    void task11ComputesTheExpectedSeriesSum(int n, double expected) {
        assertEquals(expected, SeriesTasks.sumTask11(n), 1.0e-12);
    }

    @ParameterizedTest
    @CsvSource({
            "1,0.0",
            "2,0.0",
            "5,0.0"
    })
    void task12ComputesTheExpectedSeriesProduct(int n, double expected) {
        assertEquals(expected, SeriesTasks.productTask12(n), 1.0e-12);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -9})
    void task11RejectsNonPositiveN(int n) {
        ValidationException exception = assertThrows(ValidationException.class, () -> SeriesTasks.sumTask11(n));
        assertEquals("Invalid n value '" + n + "'. Expected a positive integer.", exception.getMessage());
    }

    @Test
    void task12RejectsNonPositiveN() {
        ValidationException exception = assertThrows(ValidationException.class, () -> SeriesTasks.productTask12(0));
        assertEquals("Invalid n value '0'. Expected a positive integer.", exception.getMessage());
    }
}
