package edu.bfu.javacourse.hw04constructors.task04;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class TriangleTest {
    @Test
    void constructorCalculatesPerimeterAreaAndFormat() {
        Triangle triangle = new Triangle(3.0, 4.0, 5.0);

        assertAll(
                () -> assertEquals(3.0, triangle.getA()),
                () -> assertEquals(4.0, triangle.getB()),
                () -> assertEquals(5.0, triangle.getC()),
                () -> assertEquals(12.0, triangle.perimeter()),
                () -> assertEquals(6.0, triangle.area()),
                () -> assertEquals(
                        "Triangle[a=3.0, b=4.0, c=5.0, perimeter=12.0, area=6.0]",
                        triangle.format()));
    }

    @Test
    void copyConstructorCreatesIndependentTriangle() {
        Triangle original = new Triangle(4.0, 4.0, 4.0);
        Triangle copy = new Triangle(original);

        original.setA(5.0);

        assertAll(
                () -> assertEquals(4.0, copy.getA()),
                () -> assertEquals(4.0, copy.getB()),
                () -> assertEquals(4.0, copy.getC()));
    }

    @Test
    void settersUpdateSidesWhenTriangleRemainsValid() {
        Triangle triangle = new Triangle(5.0, 6.0, 7.0);

        triangle.setA(4.0);
        triangle.setB(5.0);
        triangle.setC(6.0);

        assertAll(
                () -> assertEquals(4.0, triangle.getA()),
                () -> assertEquals(5.0, triangle.getB()),
                () -> assertEquals(6.0, triangle.getC()));
    }

    @Test
    void rejectsInvalidSidesAndNullCopy() {
        assertAll(
                () -> assertThrows(ValidationException.class, () -> new Triangle(0.0, 4.0, 5.0)),
                () -> assertThrows(ValidationException.class, () -> new Triangle(1.0, 2.0, 3.0)),
                () -> assertThrows(ValidationException.class, () -> new Triangle(1.0, 3.0, 1.0)),
                () -> assertThrows(ValidationException.class, () -> new Triangle(5.0, 1.0, 1.0)),
                () -> assertThrows(ValidationException.class, () -> new Triangle(Double.NaN, 3.0, 3.0)),
                () -> assertThrows(ValidationException.class, () -> new Triangle(4.0, 5.0, 6.0).setB(20.0)),
                () -> assertThrows(NullPointerException.class, () -> new Triangle((Triangle) null)));
    }
}
