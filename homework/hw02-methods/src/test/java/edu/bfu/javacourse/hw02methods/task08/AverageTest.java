package edu.bfu.javacourse.hw02methods.task08;

import edu.bfu.javacourse.hw02methods.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AverageTest {
    @Test
    void returnsTrueWhenAveragesAreEqual() {
        assertTrue(Average.checkAverage(
                array("1", "2", "3", "4", "5", "6", "7", "8", "9", "10"),
                array("10", "9", "8", "7", "6", "5", "4", "3", "2", "1")
        ));
    }

    @Test
    void returnsFalseWhenAveragesDiffer() {
        assertFalse(Average.checkAverage(
                array("1", "1", "1", "1", "1", "1", "1", "1", "1", "1"),
                array("1", "1", "1", "1", "1", "1", "1", "1", "1", "2")
        ));
    }

    @Test
    void rejectsWrongArrayLength() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> Average.checkAverage(array("1"), array("1", "2", "3", "4", "5", "6", "7", "8", "9", "10"))
        );

        assertEquals("Invalid arr1 length '1'. Expected exactly 10 elements.", exception.getMessage());
    }

    private static BigDecimal[] array(String... values) {
        BigDecimal[] result = new BigDecimal[values.length];
        for (int index = 0; index < values.length; index++) {
            result[index] = new BigDecimal(values[index]);
        }
        return result;
    }
}
