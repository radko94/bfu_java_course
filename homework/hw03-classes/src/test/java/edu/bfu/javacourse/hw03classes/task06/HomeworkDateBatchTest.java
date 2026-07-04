package edu.bfu.javacourse.hw03classes.task06;

import edu.bfu.javacourse.hw03classes.ValidationException;
import edu.bfu.javacourse.hw03classes.task07.HomeworkDate;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HomeworkDateBatchTest {
    @Test
    void printsFiveDates() {
        HomeworkDateBatch batch = new HomeworkDateBatch(List.of(
                new HomeworkDate(1, 1, 1, 2025),
                new HomeworkDate(2, 1, 2, 2025),
                new HomeworkDate(3, 1, 3, 2025),
                new HomeworkDate(4, 1, 4, 2025),
                new HomeworkDate(5, 1, 5, 2025)
        ));

        assertEquals(
                "2025-01-01 (dayOfWeek=1)" + System.lineSeparator()
                        + "2025-01-02 (dayOfWeek=2)" + System.lineSeparator()
                        + "2025-01-03 (dayOfWeek=3)" + System.lineSeparator()
                        + "2025-01-04 (dayOfWeek=4)" + System.lineSeparator()
                        + "2025-01-05 (dayOfWeek=5)",
                batch.formatForPrint()
        );
    }

    @Test
    void rejectsInvalidDateCount() {
        assertEquals(
                "Invalid date count 'null'. Expected exactly 5 dates.",
                assertThrows(ValidationException.class, () -> new HomeworkDateBatch(null)).getMessage()
        );
        assertEquals(
                "Invalid date count '1'. Expected exactly 5 dates.",
                assertThrows(
                        ValidationException.class,
                        () -> new HomeworkDateBatch(List.of(new HomeworkDate(1, 1, 1, 2025)))
                ).getMessage()
        );
    }
}
