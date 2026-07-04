package edu.bfu.javacourse.hw03classes.task05;

import edu.bfu.javacourse.hw03classes.ValidationException;

public record HomeworkTime(int hour, int minute, int second, int millisecond) {
    public HomeworkTime {
        validateRange("hour", hour, 0, 23);
        validateRange("minute", minute, 0, 59);
        validateRange("second", second, 0, 59);
        validateRange("millisecond", millisecond, 0, 999);
    }

    public String formatForPrint() {
        return "%02d:%02d:%02d.%03d".formatted(hour, minute, second, millisecond);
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
