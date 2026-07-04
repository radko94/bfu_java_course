package edu.bfu.javacourse.hw03classes.task05;

import edu.bfu.javacourse.hw03classes.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HomeworkTimeTest {
    @Test
    void formatsTimeWithLeadingZeros() {
        HomeworkTime time = new HomeworkTime(9, 7, 5, 3);

        assertEquals("09:07:05.003", time.formatForPrint());
    }

    @Test
    void rejectsOutOfRangeFields() {
        assertEquals(
                "Invalid minute value '-1'. Expected an integer from 0 to 59.",
                assertThrows(ValidationException.class, () -> new HomeworkTime(0, -1, 0, 0)).getMessage()
        );
        assertEquals(
                "Invalid second value '60'. Expected an integer from 0 to 59.",
                assertThrows(ValidationException.class, () -> new HomeworkTime(0, 0, 60, 0)).getMessage()
        );
        assertEquals(
                "Invalid millisecond value '1000'. Expected an integer from 0 to 999.",
                assertThrows(ValidationException.class, () -> new HomeworkTime(0, 0, 0, 1000)).getMessage()
        );
    }
}
