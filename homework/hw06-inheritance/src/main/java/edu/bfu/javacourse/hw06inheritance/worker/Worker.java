package edu.bfu.javacourse.hw06inheritance.worker;

import edu.bfu.javacourse.hw06inheritance.Formatters;
import edu.bfu.javacourse.hw06inheritance.Validation;

import java.math.BigDecimal;

public class Worker {
    private final String names;
    private final BigDecimal salary;
    private final int experienceYears;
    private final String specialty;

    public Worker(String names, BigDecimal salary, int experienceYears, String specialty) {
        this.names = Validation.requireNonBlank("worker names", names);
        this.salary = Validation.requireNonNegative("salary", salary);
        this.experienceYears = Validation.requireNonNegative("experience years", experienceYears);
        this.specialty = Validation.requireNonBlank("specialty", specialty);
    }

    public String show() {
        return "Worker{names='" + names
                + "', salary=" + Formatters.decimal(salary)
                + ", experienceYears=" + experienceYears
                + ", specialty='" + specialty + "'}";
    }
}
