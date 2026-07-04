package edu.bfu.javacourse.hw00basics;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HollowTrianglePrinterTest {
    @Test
    void rendersATriangleWithOneRow() {
        assertEquals("o", HollowTrianglePrinter.render(1, 'o'));
    }

    @Test
    void rendersATriangleWithTwoRows() {
        assertEquals("o" + System.lineSeparator() + "oo", HollowTrianglePrinter.render(2, 'o'));
    }

    @Test
    void rendersAHollowTriangleWithMultipleRows() {
        assertEquals(
                "*"
                        + System.lineSeparator()
                        + "* *"
                        + System.lineSeparator()
                        + "*  *"
                        + System.lineSeparator()
                        + "****",
                HollowTrianglePrinter.render(4, '*')
        );
    }

    @Test
    void rejectsNonPositiveRowCounts() {
        ValidationException exception = assertThrows(
                ValidationException.class,
                () -> HollowTrianglePrinter.render(0, 'o')
        );
        assertEquals("Invalid rows value '0'. Expected a positive integer.", exception.getMessage());
    }
}
