package edu.bfu.javacourse.hw08fileio.task03.model;

import edu.bfu.javacourse.hw08fileio.ValidationException;
import java.io.Serial;

public record ArchivedTime(int hour, int minute, int second, int millisecond) implements ArchivedObject {

    @Serial
    private static final long serialVersionUID = 1L;

    public ArchivedTime {
        if (hour < 0 || hour > 23) {
            throw new ValidationException("Invalid hour value '" + hour + "'. Expected a value from 0 to 23.");
        }
        if (minute < 0 || minute > 59) {
            throw new ValidationException("Invalid minute value '" + minute + "'. Expected a value from 0 to 59.");
        }
        if (second < 0 || second > 59) {
            throw new ValidationException("Invalid second value '" + second + "'. Expected a value from 0 to 59.");
        }
        if (millisecond < 0 || millisecond > 999) {
            throw new ValidationException(
                "Invalid millisecond value '" + millisecond + "'. Expected a value from 0 to 999."
            );
        }
    }

    @Override
    public String describe() {
        return "ArchivedTime{hour=%d, minute=%d, second=%d, millisecond=%d}"
            .formatted(hour, minute, second, millisecond);
    }
}
