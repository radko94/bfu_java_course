package edu.bfu.javacourse.hw06inheritance.atom;

import edu.bfu.javacourse.hw06inheritance.Validation;

public class Atom {
    private final String name;
    private final int protonCount;
    private final int electronCount;

    public Atom(String name, int protonCount, int electronCount) {
        this.name = Validation.requireNonBlank("atom name", name);
        this.protonCount = Validation.requireNonNegative("proton count", protonCount);
        this.electronCount = Validation.requireNonNegative("electron count", electronCount);
    }

    public String name() {
        return name;
    }

    public int protonCount() {
        return protonCount;
    }

    public int electronCount() {
        return electronCount;
    }

    public String show() {
        return "Atom{name='" + name + "', protons=" + protonCount + ", electrons=" + electronCount + "}";
    }
}
