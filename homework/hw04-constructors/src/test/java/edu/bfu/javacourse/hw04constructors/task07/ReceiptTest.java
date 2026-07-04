package edu.bfu.javacourse.hw04constructors.task07;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ReceiptTest {
    @Test
    void dateConstructorAndGettersStoreValues() {
        Date date = new Date(15, 3, 2024);

        assertAll(
                () -> assertEquals(15, date.getDay()),
                () -> assertEquals(3, date.getMonth()),
                () -> assertEquals(2024, date.getYear()),
                () -> assertEquals("15.03.2024", date.format()));
    }

    @Test
    void dateCopyConstructorAndSettersWork() {
        Date original = new Date(15, 3, 2024);
        Date copy = new Date(original);

        original.setDay(20);
        original.setMonth(4);
        original.setYear(2025);

        assertAll(
                () -> assertEquals(15, copy.getDay()),
                () -> assertEquals(3, copy.getMonth()),
                () -> assertEquals(2024, copy.getYear()));
    }

    @Test
    void receiptConstructorCopyAndAccessorsAreDefensive() {
        Date originalDate = new Date(15, 3, 2024);
        Receipt original = new Receipt(originalDate, new BigDecimal("12.50"), new BigDecimal("2.50"));
        Receipt copy = new Receipt(original);
        Receipt integerReceipt = new Receipt(new Date(1, 1, 2024), new BigDecimal("10"), BigDecimal.ZERO);

        originalDate.setDay(20);
        original.setDate(new Date(1, 4, 2025));
        original.setAmount(new BigDecimal("20.00"));
        original.setTax(new BigDecimal("4.00"));

        Date exposedDate = copy.getDate();
        exposedDate.setDay(16);

        assertAll(
                () -> assertEquals("Receipt[date=15.03.2024, amount=12.5, tax=2.5]", copy.format()),
                () -> assertEquals("15.03.2024", copy.getDate().format()),
                () -> assertEquals(new BigDecimal("12.5"), copy.getAmount()),
                () -> assertEquals(new BigDecimal("2.5"), copy.getTax()),
                () -> assertNotSame(exposedDate, copy.getDate()),
                () -> assertEquals("Receipt[date=01.01.2024, amount=10, tax=0]", integerReceipt.format()));
    }

    @Test
    void dateAndReceiptRejectInvalidValues() {
        Receipt receipt = new Receipt(new Date(15, 3, 2024), new BigDecimal("12.50"), new BigDecimal("2.50"));

        assertAll(
                () -> assertThrows(ValidationException.class, () -> new Date(31, 2, 2024)),
                () -> assertThrows(ValidationException.class, () -> new Date(1, 1, 0)),
                () -> assertThrows(NullPointerException.class, () -> new Date((Date) null)),
                () -> assertThrows(NullPointerException.class, () -> new Receipt(null, BigDecimal.ONE, BigDecimal.ONE)),
                () -> assertThrows(ValidationException.class, () -> new Receipt(new Date(1, 1, 2024), new BigDecimal("-1"), BigDecimal.ZERO)),
                () -> assertThrows(ValidationException.class, () -> receipt.setAmount(null)),
                () -> assertThrows(ValidationException.class, () -> receipt.setTax(new BigDecimal("-1"))),
                () -> assertThrows(NullPointerException.class, () -> receipt.setDate(null)),
                () -> assertThrows(NullPointerException.class, () -> new Receipt((Receipt) null)));
    }
}
