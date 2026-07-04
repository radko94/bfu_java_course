package edu.bfu.javacourse.hw07multilevelinheritance.animal;

import edu.bfu.javacourse.hw07multilevelinheritance.Validation;

public class Animal {
    private final String species;
    private final String animalClass;

    public Animal(String species, String animalClass) {
        this.species = Validation.requireNonBlank("species", species);
        this.animalClass = Validation.requireNonBlank("animal class", animalClass);
    }

    protected String species() {
        return species;
    }

    protected String animalClass() {
        return animalClass;
    }

    public String show() {
        return "Animal{species='" + species + "', animalClass='" + animalClass + "'}";
    }
}
