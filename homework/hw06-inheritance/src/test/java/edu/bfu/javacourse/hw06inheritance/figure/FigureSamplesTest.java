package edu.bfu.javacourse.hw06inheritance.figure;

import edu.bfu.javacourse.hw06inheritance.ValidationException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FigureSamplesTest {
    @Test
    void returnsTenDefaultFigures() {
        List<Figure> figures = FigureSamples.defaults();

        assertEquals(10, figures.size());
        assertEquals("Circle", figures.getFirst().name());
        assertEquals("Circle{radius=3.0, area=28.274333882308138, perimeter=18.84955592153876}", figures.getFirst().show());
        assertEquals("Parallelogram{base=8.0, side=3.0, height=2.0, area=16.0, perimeter=22.0}", figures.getLast().show());
    }

    @Test
    void calculatesCircleAndSemiCircle() {
        Circle circle = new Circle(2.0d);
        SemiCircle semiCircle = new SemiCircle(2.0d);

        assertEquals(Math.PI * 4.0d, circle.area(), 1.0E-12);
        assertEquals(4.0d * Math.PI, circle.perimeter(), 1.0E-12);
        assertEquals(Math.PI * 2.0d, semiCircle.area(), 1.0E-12);
        assertEquals((2.0d * Math.PI) + 4.0d, semiCircle.perimeter(), 1.0E-12);
    }

    @Test
    void calculatesRectangleSquareTriangleAndEllipse() {
        Rectangle rectangle = new Rectangle(5.0d, 2.0d);
        Square square = new Square(6.0d);
        Triangle triangle = new Triangle(3.0d, 4.0d, 5.0d);
        Ellipse ellipse = new Ellipse(4.0d, 2.5d);

        assertEquals(10.0d, rectangle.area(), 1.0E-12);
        assertEquals(14.0d, rectangle.perimeter(), 1.0E-12);
        assertEquals(36.0d, square.area(), 1.0E-12);
        assertEquals(24.0d, square.perimeter(), 1.0E-12);
        assertEquals(6.0d, triangle.area(), 1.0E-12);
        assertEquals(12.0d, triangle.perimeter(), 1.0E-12);
        assertEquals(Math.PI * 10.0d, ellipse.area(), 1.0E-12);
        assertEquals(Math.PI * ((3.0d * 6.5d) - Math.sqrt(14.5d * 11.5d)), ellipse.perimeter(), 1.0E-12);
    }

    @Test
    void calculatesTrapezoidRhombusPentagonAndParallelogram() {
        Trapezoid trapezoid = new Trapezoid(7.0d, 5.0d, 4.0d, 4.0d, 3.0d);
        Rhombus rhombus = new Rhombus(4.0d, 3.0d);
        Pentagon pentagon = new Pentagon(5.0d);
        Parallelogram parallelogram = new Parallelogram(8.0d, 3.0d, 2.0d);

        assertEquals(18.0d, trapezoid.area(), 1.0E-12);
        assertEquals(20.0d, trapezoid.perimeter(), 1.0E-12);
        assertEquals(12.0d, rhombus.area(), 1.0E-12);
        assertEquals(16.0d, rhombus.perimeter(), 1.0E-12);
        assertEquals(Math.sqrt(5.0d * (5.0d + 2.0d * Math.sqrt(5.0d))) * 25.0d / 4.0d, pentagon.area(), 1.0E-12);
        assertEquals(25.0d, pentagon.perimeter(), 1.0E-12);
        assertEquals(16.0d, parallelogram.area(), 1.0E-12);
        assertEquals(22.0d, parallelogram.perimeter(), 1.0E-12);
    }

    @Test
    void validatesFigureDimensions() {
        assertEquals(
                "Invalid radius value '0.0'. Expected a positive number.",
                assertThrows(ValidationException.class, () -> new Circle(0.0d)).getMessage()
        );
        assertEquals(
                "Invalid triangle sides. Expected values that satisfy the triangle inequality.",
                assertThrows(ValidationException.class, () -> new Triangle(1.0d, 2.0d, 3.0d)).getMessage()
        );
        assertEquals(
                "Invalid triangle sides. Expected values that satisfy the triangle inequality.",
                assertThrows(ValidationException.class, () -> new Triangle(3.0d, 1.0d, 1.0d)).getMessage()
        );
        assertEquals(
                "Invalid triangle sides. Expected values that satisfy the triangle inequality.",
                assertThrows(ValidationException.class, () -> new Triangle(1.0d, 3.0d, 1.0d)).getMessage()
        );
    }
}
