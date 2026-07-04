package edu.bfu.javacourse.hw06inheritance.planet;

import edu.bfu.javacourse.hw06inheritance.Validation;

public class Planet {
    private final double diameterKm;
    private final double massKg;
    private final String type;
    private final String name;

    public Planet(String name, double diameterKm, double massKg, String type) {
        this.name = Validation.requireNonBlank("planet name", name);
        this.diameterKm = Validation.requirePositive("planet diameter", diameterKm);
        this.massKg = Validation.requirePositive("planet mass", massKg);
        this.type = Validation.requireNonBlank("planet type", type);
    }

    public String show() {
        return "Planet{name='" + name + "', diameterKm=" + diameterKm + ", massKg=" + massKg + ", type='" + type + "'}";
    }
}
