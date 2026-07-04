package edu.bfu.javacourse.hw03classes.task07;

import edu.bfu.javacourse.hw03classes.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReceiptTest {
    @Test
    void formatsValidReceiptData() {
        Receipt receipt = new Receipt(
                new HomeworkDate(29, 2, 4, 2024),
                new BigDecimal("123.45"),
                new BigDecimal("24.69")
        );

        assertEquals(
                "Receipt[date=2024-02-29 (dayOfWeek=4), amount=123.45, tax=24.69]",
                receipt.formatForPrint()
        );
    }

    @Test
    void rejectsInvalidDateFields() {
        assertEquals(
                "Invalid year value '0'. Expected an integer greater than 0.",
                assertThrows(ValidationException.class, () -> new HomeworkDate(1, 1, 1, 0)).getMessage()
        );
        assertEquals(
                "Invalid month value '13'. Expected an integer from 1 to 12.",
                assertThrows(ValidationException.class, () -> new HomeworkDate(1, 13, 1, 2025)).getMessage()
        );
        assertEquals(
                "Invalid month value '0'. Expected an integer from 1 to 12.",
                assertThrows(ValidationException.class, () -> new HomeworkDate(1, 0, 1, 2025)).getMessage()
        );
        assertEquals(
                "Invalid dayOfWeek value '8'. Expected an integer from 1 to 7.",
                assertThrows(ValidationException.class, () -> new HomeworkDate(1, 1, 8, 2025)).getMessage()
        );
        assertEquals(
                "Invalid dayOfMonth value '29'. Expected a valid calendar day for month 2 and year 2025.",
                assertThrows(ValidationException.class, () -> new HomeworkDate(29, 2, 5, 2025)).getMessage()
        );
    }

    @Test
    void rejectsInvalidReceiptValues() {
        assertEquals(
                "Invalid date value 'null'. Expected a valid date object.",
                assertThrows(ValidationException.class, () -> new Receipt(null, BigDecimal.ONE, BigDecimal.ZERO)).getMessage()
        );
        assertEquals(
                "Invalid amount value 'null'. Expected a decimal number.",
                assertThrows(
                        ValidationException.class,
                        () -> new Receipt(new HomeworkDate(1, 1, 1, 2025), null, BigDecimal.ZERO)
                ).getMessage()
        );
        assertEquals(
                "Invalid tax value '-1'. Expected a decimal number greater than or equal to 0.",
                assertThrows(
                        ValidationException.class,
                        () -> new Receipt(new HomeworkDate(1, 1, 1, 2025), BigDecimal.ONE, new BigDecimal("-1"))
                ).getMessage()
        );
    }
}
