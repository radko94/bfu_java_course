package edu.bfu.javacourse.hw05arraylist.task05;

import edu.bfu.javacourse.hw05arraylist.ValidationException;
import edu.bfu.javacourse.hw05arraylist.task05.model.Student;
import java.util.ArrayList;
import java.util.List;

public final class StudentCatalog {

    public ArrayList<Student> findByExactName(List<Student> students, String name) {
        if (name == null || name.isBlank()) {
            throw new ValidationException("Invalid name value. Expected a non-blank student name.");
        }

        ArrayList<Student> matches = new ArrayList<>();
        for (Student student : students) {
            if (student.names().equals(name)) {
                matches.add(student);
            }
        }
        return matches;
    }
}
