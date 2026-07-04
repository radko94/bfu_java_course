package edu.bfu.javacourse.hw04constructors.task03;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.Gender;
import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class StudentTest {
    @Test
    void constructorAndGettersStoreFields() {
        Student student = new Student("Ana", "Ivanova", 5.5, Gender.FEMALE);

        assertAll(
                () -> assertEquals("Ana", student.getFirstName()),
                () -> assertEquals("Ivanova", student.getLastName()),
                () -> assertEquals(5.5, student.getGrade()),
                () -> assertEquals(Gender.FEMALE, student.getGender()),
                () -> assertEquals(
                        "Student[firstName=Ana, lastName=Ivanova, grade=5.5, gender=FEMALE]",
                        student.format()));
    }

    @Test
    void copyConstructorCreatesIndependentStudent() {
        Student original = new Student("Ana", "Ivanova", 5.5, Gender.FEMALE);
        Student copy = new Student(original);

        original.setFirstName("Maria");
        original.setLastName("Petrova");
        original.setGrade(6.0);
        original.setGender(Gender.OTHER);

        assertAll(
                () -> assertEquals("Ana", copy.getFirstName()),
                () -> assertEquals("Ivanova", copy.getLastName()),
                () -> assertEquals(5.5, copy.getGrade()),
                () -> assertEquals(Gender.FEMALE, copy.getGender()));
    }

    @Test
    void settersUpdateFields() {
        Student student = new Student("Ana", "Ivanova", 5.5, Gender.FEMALE);

        student.setFirstName("Maria");
        student.setLastName("Petrova");
        student.setGrade(6.0);
        student.setGender(Gender.OTHER);

        assertAll(
                () -> assertEquals("Maria", student.getFirstName()),
                () -> assertEquals("Petrova", student.getLastName()),
                () -> assertEquals(6.0, student.getGrade()),
                () -> assertEquals(Gender.OTHER, student.getGender()));
    }

    @Test
    void rejectsInvalidValuesAndNullUsage() {
        Student student = new Student("Ana", "Ivanova", 5.5, Gender.FEMALE);

        assertAll(
                () -> assertThrows(ValidationException.class, () -> new Student(null, "Ivanova", 5.5, Gender.FEMALE)),
                () -> assertThrows(ValidationException.class, () -> new Student(" ", "Ivanova", 5.5, Gender.FEMALE)),
                () -> assertThrows(ValidationException.class, () -> new Student("Ana", "", 5.5, Gender.FEMALE)),
                () -> assertThrows(ValidationException.class, () -> new Student("Ana", "Ivanova", 1.0, Gender.FEMALE)),
                () -> assertThrows(ValidationException.class, () -> student.setLastName(null)),
                () -> assertThrows(ValidationException.class, () -> student.setGrade(Double.NaN)),
                () -> assertThrows(NullPointerException.class, () -> new Student("Ana", "Ivanova", 5.5, null)),
                () -> assertThrows(ValidationException.class, () -> student.setGrade(6.5)),
                () -> assertThrows(NullPointerException.class, () -> student.setGender(null)),
                () -> assertThrows(NullPointerException.class, () -> new Student((Student) null)));
    }
}
