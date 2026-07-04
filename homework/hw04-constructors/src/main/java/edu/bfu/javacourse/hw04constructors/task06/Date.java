package edu.bfu.javacourse.hw04constructors.task06;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.time.DayOfWeek;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Objects;

public final class Date {
    private int dayOfMonth;
    private int month;
    private int dayOfWeek;
    private int year;

    public Date(int dayOfMonth, int month, int dayOfWeek, int year) {
        update(dayOfMonth, month, dayOfWeek, year);
    }

    public Date(Date other) {
        this(Objects.requireNonNull(other, "other date must not be null").dayOfMonth,
                other.month,
                other.dayOfWeek,
                other.year);
    }

    public int getDayOfMonth() {
        return dayOfMonth;
    }

    public void setDayOfMonth(int dayOfMonth) {
        update(dayOfMonth, month, dayOfWeek, year);
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        update(dayOfMonth, month, dayOfWeek, year);
    }

    public int getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(int dayOfWeek) {
        update(dayOfMonth, month, dayOfWeek, year);
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        update(dayOfMonth, month, dayOfWeek, year);
    }

    public String format() {
        String dayName = DayOfWeek.of(dayOfWeek).getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        return "%02d.%02d.%04d (%s)".formatted(dayOfMonth, month, year, dayName);
    }

    private void update(int newDayOfMonth, int newMonth, int newDayOfWeek, int newYear) {
        validateDayOfWeek(newDayOfWeek);
        validateYear(newYear);

        try {
            LocalDate.of(newYear, newMonth, newDayOfMonth);
        } catch (DateTimeException ex) {
            throw new ValidationException(
                    "Invalid date values dayOfMonth='%s', month='%s', year='%s'. Expected a real calendar date."
                            .formatted(newDayOfMonth, newMonth, newYear));
        }

        this.dayOfMonth = newDayOfMonth;
        this.month = newMonth;
        this.dayOfWeek = newDayOfWeek;
        this.year = newYear;
    }

    private static void validateDayOfWeek(int value) {
        if (value < 1 || value > 7) {
            throw new ValidationException(
                    "Invalid dayOfWeek value '%s'. Expected an integer from 1 to 7.".formatted(value));
        }
    }

    private static void validateYear(int value) {
        if (value < 1) {
            throw new ValidationException(
                    "Invalid year value '%s'. Expected a positive integer.".formatted(value));
        }
    }
}
