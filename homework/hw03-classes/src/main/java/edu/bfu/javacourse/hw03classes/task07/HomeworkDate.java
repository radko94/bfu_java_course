package edu.bfu.javacourse.hw03classes.task07;

import edu.bfu.javacourse.hw03classes.ValidationException;

import java.time.DateTimeException;
import java.time.LocalDate;

public record HomeworkDate(int dayOfMonth, int month, int dayOfWeek, int year) {
    public HomeworkDate {
        if (year <= 0) {
            throw new ValidationException("Invalid year value '%d'. Expected an integer greater than 0.".formatted(year));
        }
        validateRange("month", month, 1, 12);
        validateRange("dayOfWeek", dayOfWeek, 1, 7);
        try {
            LocalDate.of(year, month, dayOfMonth);
        } catch (DateTimeException exception) {
            throw new ValidationException(
                    "Invalid dayOfMonth value '%d'. Expected a valid calendar day for month %d and year %d."
                            .formatted(dayOfMonth, month, year)
            );
        }
    }

    public String formatForPrint() {
        return "%04d-%02d-%02d (dayOfWeek=%d)".formatted(year, month, dayOfMonth, dayOfWeek);
    }

    private static void validateRange(String fieldName, int value, int minimum, int maximum) {
        if (value < minimum || value > maximum) {
            throw new ValidationException(
                    "Invalid %s value '%d'. Expected an integer from %d to %d."
                            .formatted(fieldName, value, minimum, maximum)
            );
        }
    }
}
