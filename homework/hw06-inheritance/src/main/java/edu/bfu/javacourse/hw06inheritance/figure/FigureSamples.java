package edu.bfu.javacourse.hw06inheritance.figure;

import edu.bfu.javacourse.hw06inheritance.Validation;

import java.util.List;

public final class FigureSamples {
    private FigureSamples() {
    }

    public static List<Figure> defaults() {
        return List.of(
                new Circle(3.0d),
                new SemiCircle(4.0d),
                new Rectangle(5.0d, 2.0d),
                new Square(6.0d),
                new Triangle(3.0d, 4.0d, 5.0d),
                new Ellipse(4.0d, 2.5d),
                new Trapezoid(7.0d, 5.0d, 4.0d, 4.0d, 3.0d),
                new Rhombus(4.0d, 3.0d),
                new Pentagon(5.0d),
                new Parallelogram(8.0d, 3.0d, 2.0d)
        );
    }
}

final class Circle extends Figure {
    private final double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = Validation.requirePositive("radius", radius);
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2.0d * Math.PI * radius;
    }

    @Override
    protected String dimensions() {
        return "radius=" + radius;
    }
}

final class SemiCircle extends Figure {
    private final double radius;

    SemiCircle(double radius) {
        super("SemiCircle");
        this.radius = Validation.requirePositive("radius", radius);
    }

    @Override
    public double area() {
        return Math.PI * radius * radius / 2.0d;
    }

    @Override
    public double perimeter() {
        return Math.PI * radius + (2.0d * radius);
    }

    @Override
    protected String dimensions() {
        return "radius=" + radius;
    }
}

final class Rectangle extends Figure {
    private final double width;
    private final double height;

    Rectangle(double width, double height) {
        super("Rectangle");
        this.width = Validation.requirePositive("width", width);
        this.height = Validation.requirePositive("height", height);
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2.0d * (width + height);
    }

    @Override
    protected String dimensions() {
        return "width=" + width + ", height=" + height;
    }
}

final class Square extends Figure {
    private final double side;

    Square(double side) {
        super("Square");
        this.side = Validation.requirePositive("side", side);
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public double perimeter() {
        return 4.0d * side;
    }

    @Override
    protected String dimensions() {
        return "side=" + side;
    }
}

final class Triangle extends Figure {
    private final double sideA;
    private final double sideB;
    private final double sideC;

    Triangle(double sideA, double sideB, double sideC) {
        super("Triangle");
        this.sideA = Validation.requirePositive("sideA", sideA);
        this.sideB = Validation.requirePositive("sideB", sideB);
        this.sideC = Validation.requirePositive("sideC", sideC);
        if (sideA + sideB <= sideC || sideA + sideC <= sideB || sideB + sideC <= sideA) {
            throw new edu.bfu.javacourse.hw06inheritance.ValidationException(
                    "Invalid triangle sides. Expected values that satisfy the triangle inequality."
            );
        }
    }

    @Override
    public double area() {
        double semiPerimeter = perimeter() / 2.0d;
        return Math.sqrt(semiPerimeter * (semiPerimeter - sideA) * (semiPerimeter - sideB) * (semiPerimeter - sideC));
    }

    @Override
    public double perimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    protected String dimensions() {
        return "sideA=" + sideA + ", sideB=" + sideB + ", sideC=" + sideC;
    }
}

final class Ellipse extends Figure {
    private final double semiMajorAxis;
    private final double semiMinorAxis;

    Ellipse(double semiMajorAxis, double semiMinorAxis) {
        super("Ellipse");
        this.semiMajorAxis = Validation.requirePositive("semiMajorAxis", semiMajorAxis);
        this.semiMinorAxis = Validation.requirePositive("semiMinorAxis", semiMinorAxis);
    }

    @Override
    public double area() {
        return Math.PI * semiMajorAxis * semiMinorAxis;
    }

    @Override
    public double perimeter() {
        double a = semiMajorAxis;
        double b = semiMinorAxis;
        return Math.PI * ((3.0d * (a + b)) - Math.sqrt((3.0d * a + b) * (a + 3.0d * b)));
    }

    @Override
    protected String dimensions() {
        return "semiMajorAxis=" + semiMajorAxis + ", semiMinorAxis=" + semiMinorAxis;
    }
}

final class Trapezoid extends Figure {
    private final double baseA;
    private final double baseB;
    private final double sideC;
    private final double sideD;
    private final double height;

    Trapezoid(double baseA, double baseB, double sideC, double sideD, double height) {
        super("Trapezoid");
        this.baseA = Validation.requirePositive("baseA", baseA);
        this.baseB = Validation.requirePositive("baseB", baseB);
        this.sideC = Validation.requirePositive("sideC", sideC);
        this.sideD = Validation.requirePositive("sideD", sideD);
        this.height = Validation.requirePositive("height", height);
    }

    @Override
    public double area() {
        return (baseA + baseB) * height / 2.0d;
    }

    @Override
    public double perimeter() {
        return baseA + baseB + sideC + sideD;
    }

    @Override
    protected String dimensions() {
        return "baseA=" + baseA + ", baseB=" + baseB + ", sideC=" + sideC + ", sideD=" + sideD + ", height=" + height;
    }
}

final class Rhombus extends Figure {
    private final double side;
    private final double height;

    Rhombus(double side, double height) {
        super("Rhombus");
        this.side = Validation.requirePositive("side", side);
        this.height = Validation.requirePositive("height", height);
    }

    @Override
    public double area() {
        return side * height;
    }

    @Override
    public double perimeter() {
        return 4.0d * side;
    }

    @Override
    protected String dimensions() {
        return "side=" + side + ", height=" + height;
    }
}

final class Pentagon extends Figure {
    private final double side;

    Pentagon(double side) {
        super("Pentagon");
        this.side = Validation.requirePositive("side", side);
    }

    @Override
    public double area() {
        return Math.sqrt(5.0d * (5.0d + 2.0d * Math.sqrt(5.0d))) * side * side / 4.0d;
    }

    @Override
    public double perimeter() {
        return 5.0d * side;
    }

    @Override
    protected String dimensions() {
        return "side=" + side;
    }
}

final class Parallelogram extends Figure {
    private final double base;
    private final double side;
    private final double height;

    Parallelogram(double base, double side, double height) {
        super("Parallelogram");
        this.base = Validation.requirePositive("base", base);
        this.side = Validation.requirePositive("side", side);
        this.height = Validation.requirePositive("height", height);
    }

    @Override
    public double area() {
        return base * height;
    }

    @Override
    public double perimeter() {
        return 2.0d * (base + side);
    }

    @Override
    protected String dimensions() {
        return "base=" + base + ", side=" + side + ", height=" + height;
    }
}
