package edu.bfu.javacourse.hw04constructors.task07;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Objects;

public final class Date {
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        update(day, month, year);
    }

    public Date(Date other) {
        this(Objects.requireNonNull(other, "other date must not be null").day, other.month, other.year);
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        update(day, month, year);
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        update(day, month, year);
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        update(day, month, year);
    }

    public String format() {
        return "%02d.%02d.%04d".formatted(day, month, year);
    }

    private void update(int newDay, int newMonth, int newYear) {
        if (newYear < 1) {
            throw new ValidationException(
                    "Invalid year value '%s'. Expected a positive integer.".formatted(newYear));
        }
        try {
            LocalDate.of(newYear, newMonth, newDay);
        } catch (DateTimeException ex) {
            throw new ValidationException(
                    "Invalid date values day='%s', month='%s', year='%s'. Expected a real calendar date."
                            .formatted(newDay, newMonth, newYear));
        }
        day = newDay;
        month = newMonth;
        year = newYear;
    }
}
