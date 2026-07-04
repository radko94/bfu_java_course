package edu.bfu.javacourse.hw04constructors.task05;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.util.Objects;

public final class Time {
    private int hour;
    private int minute;
    private int second;
    private int millisecond;

    public Time(int hour, int minute, int second, int millisecond) {
        update(hour, minute, second, millisecond);
    }

    public Time(Time other) {
        this(Objects.requireNonNull(other, "other time must not be null").hour,
                other.minute,
                other.second,
                other.millisecond);
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        update(hour, minute, second, millisecond);
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        update(hour, minute, second, millisecond);
    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int second) {
        update(hour, minute, second, millisecond);
    }

    public int getMillisecond() {
        return millisecond;
    }

    public void setMillisecond(int millisecond) {
        update(hour, minute, second, millisecond);
    }

    public String format() {
        return "%02d:%02d:%02d.%03d".formatted(hour, minute, second, millisecond);
    }

    private void update(int newHour, int newMinute, int newSecond, int newMillisecond) {
        validateRange(newHour, 0, 23, "hour");
        validateRange(newMinute, 0, 59, "minute");
        validateRange(newSecond, 0, 59, "second");
        validateRange(newMillisecond, 0, 999, "millisecond");
        hour = newHour;
        minute = newMinute;
        second = newSecond;
        millisecond = newMillisecond;
    }

    private static void validateRange(int value, int minimum, int maximum, String fieldName) {
        if (value < minimum || value > maximum) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected an integer from %s to %s."
                            .formatted(fieldName, value, minimum, maximum));
        }
    }
}
