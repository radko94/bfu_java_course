package edu.bfu.javacourse.hw04constructors.task05;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class TimeTest {
    @Test
    void constructorStoresFieldsAndFormatsTime() {
        Time time = new Time(9, 5, 7, 45);

        assertAll(
                () -> assertEquals(9, time.getHour()),
                () -> assertEquals(5, time.getMinute()),
                () -> assertEquals(7, time.getSecond()),
                () -> assertEquals(45, time.getMillisecond()),
                () -> assertEquals("09:05:07.045", time.format()));
    }

    @Test
    void copyConstructorCreatesIndependentTime() {
        Time original = new Time(9, 5, 7, 45);
        Time copy = new Time(original);

        original.setHour(10);
        original.setMinute(20);
        original.setSecond(30);
        original.setMillisecond(400);

        assertAll(
                () -> assertEquals(9, copy.getHour()),
                () -> assertEquals(5, copy.getMinute()),
                () -> assertEquals(7, copy.getSecond()),
                () -> assertEquals(45, copy.getMillisecond()));
    }

    @Test
    void settersUpdateFields() {
        Time time = new Time(0, 0, 0, 0);

        time.setHour(23);
        time.setMinute(59);
        time.setSecond(58);
        time.setMillisecond(999);

        assertAll(
                () -> assertEquals(23, time.getHour()),
                () -> assertEquals(59, time.getMinute()),
                () -> assertEquals(58, time.getSecond()),
                () -> assertEquals(999, time.getMillisecond()));
    }

    @Test
    void rejectsInvalidValuesAndNullCopy() {
        Time time = new Time(9, 5, 7, 45);

        assertAll(
                () -> assertThrows(ValidationException.class, () -> new Time(24, 0, 0, 0)),
                () -> assertThrows(ValidationException.class, () -> time.setMinute(60)),
                () -> assertThrows(ValidationException.class, () -> time.setSecond(-1)),
                () -> assertThrows(ValidationException.class, () -> time.setMillisecond(1000)),
                () -> assertThrows(NullPointerException.class, () -> new Time((Time) null)));
    }
}
