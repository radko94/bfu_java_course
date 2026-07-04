package edu.bfu.javacourse.hw03classes.task03;

import edu.bfu.javacourse.hw03classes.ValidationException;

import java.util.List;

public record StudentRoster(List<Student> students) {
    public StudentRoster {
        if (students == null || students.size() != 4) {
            throw new ValidationException(
                    "Invalid student count '%s'. Expected exactly 4 students."
                            .formatted(students == null ? "null" : students.size())
            );
        }
        students = List.copyOf(students);
    }

    public String formatForPrint() {
        return String.join(System.lineSeparator(), students.stream()
                .map(Student::formatForPrint)
                .toList());
    }
}
