package edu.bfu.javacourse.hw06inheritance.figure;

public abstract class Figure {
    private final String name;

    protected Figure(String name) {
        this.name = name;
    }

    public final String name() {
        return name;
    }

    public abstract double area();

    public abstract double perimeter();

    protected abstract String dimensions();

    public final String show() {
        return name + "{" + dimensions() + ", area=" + area() + ", perimeter=" + perimeter() + "}";
    }
}
