package edu.bfu.javacourse.hw03classes.task02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CoordinatePointTest {
    @Test
    void calculatesEuclideanDistance() {
        CoordinatePoint first = new CoordinatePoint(0.0, 0.0);
        CoordinatePoint second = new CoordinatePoint(3.0, 4.0);

        assertEquals(5.0, first.distanceTo(second));
        assertEquals("Point[x=0.0, y=0.0]", first.formatForPrint());
    }
}
