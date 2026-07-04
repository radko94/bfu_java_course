package edu.bfu.javacourse.hw02methods.task02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PointTest {
    @Test
    void calculatesDistanceForDistinctPoints() {
        assertEquals(5.0, Point.distance(0, 0, 3, 4));
    }

    @Test
    void calculatesDistanceForIdenticalPoints() {
        assertEquals(0.0, Point.distance(2.5, -3.5, 2.5, -3.5));
    }
}
