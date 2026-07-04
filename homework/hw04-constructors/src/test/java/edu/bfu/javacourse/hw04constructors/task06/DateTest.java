package edu.bfu.javacourse.hw04constructors.task06;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class DateTest {
    @Test
    void constructorStoresValuesAndFormatsDate() {
        Date date = new Date(29, 2, 4, 2024);

        assertAll(
                () -> assertEquals(29, date.getDayOfMonth()),
                () -> assertEquals(2, date.getMonth()),
                () -> assertEquals(4, date.getDayOfWeek()),
                () -> assertEquals(2024, date.getYear()),
                () -> assertEquals("29.02.2024 (Thursday)", date.format()));
    }

    @Test
    void copyConstructorCreatesIndependentDate() {
        Date original = new Date(1, 1, 1, 2024);
        Date copy = new Date(original);

        original.setDayOfMonth(2);
        original.setDayOfWeek(2);

        assertAll(
                () -> assertEquals(1, copy.getDayOfMonth()),
                () -> assertEquals(1, copy.getMonth()),
                () -> assertEquals(1, copy.getDayOfWeek()),
                () -> assertEquals(2024, copy.getYear()));
    }

    @Test
    void settersUpdateValuesWhenCombinationRemainsValid() {
        assertAll(
                () -> {
                    Date date = new Date(1, 1, 1, 2024);
                    date.setYear(2029);
                    assertEquals("01.01.2029 (Monday)", date.format());
                },
                () -> {
                    Date date = new Date(1, 1, 1, 2024);
                    date.setMonth(10);
                    date.setDayOfMonth(7);
                    date.setDayOfWeek(1);
                    assertEquals("07.10.2024 (Monday)", date.format());
                });
    }

    @Test
    void rejectsInvalidCalendarValuesAndNullCopy() {
        Date date = new Date(29, 2, 4, 2024);

        assertAll(
                () -> assertThrows(ValidationException.class, () -> new Date(31, 2, 6, 2024)),
                () -> assertThrows(ValidationException.class, () -> new Date(1, 1, 0, 2024)),
                () -> assertThrows(ValidationException.class, () -> new Date(1, 1, 8, 2024)),
                () -> assertThrows(ValidationException.class, () -> date.setYear(0)),
                () -> assertThrows(ValidationException.class, () -> date.setMonth(13)),
                () -> assertThrows(ValidationException.class, () -> date.setDayOfMonth(31)),
                () -> assertThrows(ValidationException.class, () -> date.setDayOfWeek(8)),
                () -> assertThrows(NullPointerException.class, () -> new Date((Date) null)));
    }
}
