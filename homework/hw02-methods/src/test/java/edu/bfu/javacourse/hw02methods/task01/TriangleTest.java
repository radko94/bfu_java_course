package edu.bfu.javacourse.hw02methods.task01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TriangleTest {
    @Test
    void calculatesTriangleArea() {
        assertEquals(6.0, Triangle.area(4.0, 3.0));
    }

    @Test
    void returnsMinusOneForNegativeArguments() {
        assertEquals(-1.0, Triangle.area(-4.0, 3.0));
        assertEquals(-1.0, Triangle.area(4.0, -3.0));
    }

    @Test
    void allowsZeroDimensions() {
        assertEquals(0.0, Triangle.area(0.0, 3.0));
    }
}
