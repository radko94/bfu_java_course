package edu.bfu.javacourse.hw05arraylist.task05;

import edu.bfu.javacourse.hw05arraylist.ValidationException;
import edu.bfu.javacourse.hw05arraylist.task05.model.Student;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class StudentCsvFileLoader {

    private static final int EXPECTED_STUDENT_COUNT = 10;

    public List<Student> load(Path path) throws IOException {
        if (path == null) {
            throw new ValidationException("Missing students file path. Provide a readable CSV file path.");
        }
        if (!Files.exists(path)) {
            throw new ValidationException("Students file '" + path + "' was not found. Provide an existing CSV file.");
        }

        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        if (lines.size() != EXPECTED_STUDENT_COUNT) {
            throw new ValidationException(
                "Invalid student count '" + lines.size() + "' in '" + path + "'. Expected exactly 10 students."
            );
        }

        ArrayList<Student> students = new ArrayList<>(EXPECTED_STUDENT_COUNT);
        for (int index = 0; index < lines.size(); index++) {
            students.add(parseLine(lines.get(index), index + 1));
        }
        return students;
    }

    private Student parseLine(String line, int lineNumber) {
        String[] parts = line.split(";", -1);
        if (parts.length != 4) {
            throw new ValidationException(
                "Invalid student record on line " + lineNumber + ". Expected format 'name;age;grade;gender'."
            );
        }

        String name = parts[0].trim();
        String ageToken = parts[1].trim();
        String gradeToken = parts[2].trim();
        String gender = parts[3].trim();
        try {
            return new Student(name, Integer.parseInt(ageToken), Double.parseDouble(gradeToken), gender);
        } catch (NumberFormatException exception) {
            throw new ValidationException(
                "Invalid numeric value on student line " + lineNumber + ". Expected age as int and grade as decimal.",
                exception
            );
        }
    }
}
