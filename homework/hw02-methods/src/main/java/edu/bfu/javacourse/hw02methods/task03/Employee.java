package edu.bfu.javacourse.hw02methods.task03;

import edu.bfu.javacourse.hw02methods.ValidationException;

public final class Employee {
    private Employee() {
    }

    public static String formatEmployee(String fname, String lname, int age, String position) {
        if (age < 0) {
            throw new ValidationException(
                    "Invalid age value '" + age + "'. Expected a non-negative integer."
            );
        }

        return "Name:" + System.lineSeparator()
                + fname + " " + lname + System.lineSeparator()
                + "Age:" + System.lineSeparator()
                + age + System.lineSeparator()
                + "Position:" + System.lineSeparator()
                + position;
    }
}
