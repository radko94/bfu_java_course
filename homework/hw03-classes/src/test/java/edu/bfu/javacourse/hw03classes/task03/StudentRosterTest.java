package edu.bfu.javacourse.hw03classes.task03;

import edu.bfu.javacourse.hw03classes.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StudentRosterTest {
    @Test
    void printsTheEnteredStudents() {
        StudentRoster roster = new StudentRoster(List.of(
                new Student("Ivan", "Ivanov", new BigDecimal("5.5"), "male"),
                new Student("Maria", "Petrova", new BigDecimal("6"), "female"),
                new Student("Georgi", "Dimitrov", new BigDecimal("4"), "male"),
                new Student("Elena", "Stoyanova", new BigDecimal("5"), "female")
        ));

        assertEquals(
                "Student[firstName=Ivan, lastName=Ivanov, grade=5.5, gender=male]" + System.lineSeparator()
                        + "Student[firstName=Maria, lastName=Petrova, grade=6, gender=female]" + System.lineSeparator()
                        + "Student[firstName=Georgi, lastName=Dimitrov, grade=4, gender=male]" + System.lineSeparator()
                        + "Student[firstName=Elena, lastName=Stoyanova, grade=5, gender=female]",
                roster.formatForPrint()
        );
    }

    @Test
    void rejectsInvalidStudentData() {
        ValidationException blankName = assertThrows(
                ValidationException.class,
                () -> new Student(" ", "Ivanov", new BigDecimal("5"), "male")
        );
        ValidationException nullGender = assertThrows(
                ValidationException.class,
                () -> new Student("Ivan", "Ivanov", new BigDecimal("5"), null)
        );
        ValidationException nullGrade = assertThrows(
                ValidationException.class,
                () -> new Student("Ivan", "Ivanov", null, "male")
        );
        ValidationException nullRoster = assertThrows(
                ValidationException.class,
                () -> new StudentRoster(null)
        );
        ValidationException invalidCount = assertThrows(
                ValidationException.class,
                () -> new StudentRoster(List.of(new Student("Ivan", "Ivanov", new BigDecimal("5"), "male")))
        );

        assertEquals("Invalid firstName value ' '. Expected a non-blank string.", blankName.getMessage());
        assertEquals("Invalid gender value 'null'. Expected a non-blank string.", nullGender.getMessage());
        assertEquals("Invalid grade value 'null'. Expected a decimal number.", nullGrade.getMessage());
        assertEquals("Invalid student count 'null'. Expected exactly 4 students.", nullRoster.getMessage());
        assertEquals("Invalid student count '1'. Expected exactly 4 students.", invalidCount.getMessage());
    }
}
