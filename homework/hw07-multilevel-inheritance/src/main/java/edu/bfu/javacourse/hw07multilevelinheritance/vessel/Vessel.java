package edu.bfu.javacourse.hw07multilevelinheritance.vessel;

import edu.bfu.javacourse.hw07multilevelinheritance.Validation;

public class Vessel {
    private final String type;

    public Vessel(String type) {
        this.type = Validation.requireNonBlank("vessel type", type);
    }

    protected String type() {
        return type;
    }

    public String show() {
        return "Vessel{type='" + type + "'}";
    }
}
