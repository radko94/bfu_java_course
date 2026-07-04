package edu.bfu.javacourse.hw02methods.task03;

import edu.bfu.javacourse.hw02methods.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeTest {
    @Test
    void formatsEmployeeData() {
        assertEquals(
                "Name:" + System.lineSeparator()
                        + "Ivan Ivanov" + System.lineSeparator()
                        + "Age:" + System.lineSeparator()
                        + "34" + System.lineSeparator()
                        + "Position:" + System.lineSeparator()
                        + "Manager",
                Employee.formatEmployee("Ivan", "Ivanov", 34, "Manager")
        );
    }

    @Test
    void rejectsNegativeAge() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> Employee.formatEmployee("Ivan", "Ivanov", -1, "Manager")
        );

        assertEquals("Invalid age value '-1'. Expected a non-negative integer.", exception.getMessage());
    }
}
