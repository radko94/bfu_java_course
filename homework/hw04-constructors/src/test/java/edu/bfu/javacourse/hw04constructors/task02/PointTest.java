package edu.bfu.javacourse.hw04constructors.task02;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class PointTest {
    @Test
    void constructorAndGettersStoreCoordinates() {
        Point point = new Point(1.5, -2.25);

        assertAll(
                () -> assertEquals(1.5, point.getX()),
                () -> assertEquals(-2.25, point.getY()));
    }

    @Test
    void copyConstructorCreatesIndependentCopy() {
        Point original = new Point(2.0, 3.0);
        Point copy = new Point(original);

        original.setX(9.0);
        original.setY(10.0);

        assertAll(
                () -> assertEquals(2.0, copy.getX()),
                () -> assertEquals(3.0, copy.getY()),
                () -> assertNotEquals(original.getX(), copy.getX()),
                () -> assertNotEquals(original.getY(), copy.getY()));
    }

    @Test
    void settersUpdateCoordinates() {
        Point point = new Point(0.0, 0.0);

        point.setX(-4.5);
        point.setY(7.25);

        assertAll(
                () -> assertEquals(-4.5, point.getX()),
                () -> assertEquals(7.25, point.getY()));
    }

    @Test
    void distanceToComputesEuclideanDistance() {
        Point first = new Point(0.0, 0.0);
        Point second = new Point(3.0, 4.0);

        assertEquals(5.0, first.distanceTo(second));
    }

    @Test
    void rejectsNonFiniteCoordinatesAndNullCopies() {
        assertAll(
                () -> assertThrows(ValidationException.class, () -> new Point(Double.NaN, 0.0)),
                () -> assertThrows(ValidationException.class, () -> new Point(0.0, Double.POSITIVE_INFINITY)),
                () -> assertThrows(ValidationException.class, () -> new Point(1.0, 2.0).setX(Double.NEGATIVE_INFINITY)),
                () -> assertThrows(NullPointerException.class, () -> new Point((Point) null)),
                () -> assertThrows(NullPointerException.class, () -> new Point(1.0, 2.0).distanceTo(null)));
    }
}
