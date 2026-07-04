package edu.bfu.javacourse.hw06inheritance.worker;

import java.math.BigDecimal;
import java.util.List;

public final class WorkerSamples {
    private WorkerSamples() {
    }

    public static List<Worker> defaults() {
        return List.of(
                new Janitor("Milena Ivanova", new BigDecimal("1100.00"), 4),
                new Accountant("Petar Georgiev", new BigDecimal("2100.00"), 9),
                new Programmer("Raya Dimitrova", new BigDecimal("4200.00"), 7),
                new Manager("Stoyan Kolev", new BigDecimal("3600.00"), 11),
                new PublicRelationsSpecialist("Nina Petrova", new BigDecimal("2400.00"), 5)
        );
    }
}

final class Janitor extends Worker {
    Janitor(String names, java.math.BigDecimal salary, int experienceYears) {
        super(names, salary, experienceYears, "janitor");
    }
}

final class Accountant extends Worker {
    Accountant(String names, java.math.BigDecimal salary, int experienceYears) {
        super(names, salary, experienceYears, "accountant");
    }
}

final class Programmer extends Worker {
    Programmer(String names, java.math.BigDecimal salary, int experienceYears) {
        super(names, salary, experienceYears, "programmer");
    }
}

final class Manager extends Worker {
    Manager(String names, java.math.BigDecimal salary, int experienceYears) {
        super(names, salary, experienceYears, "manager");
    }
}

final class PublicRelationsSpecialist extends Worker {
    PublicRelationsSpecialist(String names, java.math.BigDecimal salary, int experienceYears) {
        super(names, salary, experienceYears, "PR");
    }
}
