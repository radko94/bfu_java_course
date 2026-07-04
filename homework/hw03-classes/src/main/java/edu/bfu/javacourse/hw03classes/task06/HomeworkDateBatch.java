package edu.bfu.javacourse.hw03classes.task06;

import edu.bfu.javacourse.hw03classes.ValidationException;
import edu.bfu.javacourse.hw03classes.task07.HomeworkDate;

import java.util.List;

public record HomeworkDateBatch(List<HomeworkDate> dates) {
    public HomeworkDateBatch {
        if (dates == null || dates.size() != 5) {
            throw new ValidationException(
                    "Invalid date count '%s'. Expected exactly 5 dates."
                            .formatted(dates == null ? "null" : dates.size())
            );
        }
        dates = List.copyOf(dates);
    }

    public String formatForPrint() {
        return String.join(System.lineSeparator(), dates.stream()
                .map(HomeworkDate::formatForPrint)
                .toList());
    }
}
