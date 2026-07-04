package edu.bfu.javacourse.hw03classes.task04;

import edu.bfu.javacourse.hw03classes.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TriangleTest {
    @Test
    void createsTriangleAndCalculatesAngles() {
        Triangle triangle = Triangle.fromSides(3.0, 4.0, 5.0);

        assertEquals("Triangle[a=3, b=4, c=5, alpha=36.86989764584401, beta=53.13010235415599, gamma=90]",
                triangle.formatForPrint());
    }

    @Test
    void rejectsInvalidSides() {
        assertEquals(
                "Invalid a value '0'. Expected a decimal number greater than 0.",
                assertThrows(ValidationException.class, () -> Triangle.fromSides(0.0, 4.0, 5.0)).getMessage()
        );
        assertEquals(
                "Invalid b value '0'. Expected a decimal number greater than 0.",
                assertThrows(ValidationException.class, () -> Triangle.fromSides(3.0, 0.0, 5.0)).getMessage()
        );
        assertEquals(
                "Invalid c value '0'. Expected a decimal number greater than 0.",
                assertThrows(ValidationException.class, () -> Triangle.fromSides(3.0, 4.0, 0.0)).getMessage()
        );
        assertEquals(
                "Invalid triangle sides '1, 2, 3'. Expected three positive lengths that satisfy the triangle inequality.",
                assertThrows(ValidationException.class, () -> Triangle.fromSides(1.0, 2.0, 3.0)).getMessage()
        );
        assertEquals(
                "Invalid triangle sides '1, 3, 2'. Expected three positive lengths that satisfy the triangle inequality.",
                assertThrows(ValidationException.class, () -> Triangle.fromSides(1.0, 3.0, 2.0)).getMessage()
        );
        assertEquals(
                "Invalid triangle sides '3, 1, 2'. Expected three positive lengths that satisfy the triangle inequality.",
                assertThrows(ValidationException.class, () -> Triangle.fromSides(3.0, 1.0, 2.0)).getMessage()
        );
    }
}
