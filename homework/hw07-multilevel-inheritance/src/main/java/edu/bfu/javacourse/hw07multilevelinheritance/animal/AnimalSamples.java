package edu.bfu.javacourse.hw07multilevelinheritance.animal;

import edu.bfu.javacourse.hw07multilevelinheritance.Validation;

import java.util.List;

public final class AnimalSamples {
    private AnimalSamples() {
    }

    public static List<Animal> defaults() {
        return List.of(
                new Siamese("Luna", 3),
                new Persian("Milo", 2),
                new MaineCoon("Oscar", 5)
        );
    }
}

class Cat extends Animal {
    private final String breed;

    Cat(String breed) {
        super("dog", "mammal");
        this.breed = Validation.requireNonBlank("breed", breed);
    }

    protected String breed() {
        return breed;
    }

    @Override
    public String show() {
        return "Cat{species='" + species() + "', animalClass='" + animalClass() + "', breed='" + breed + "'}";
    }
}

final class Siamese extends Cat {
    private final String name;
    private final int age;

    Siamese(String name, int age) {
        super("Siamese");
        this.name = Validation.requireNonBlank("cat name", name);
        this.age = Validation.requirePositive("cat age", age);
    }

    @Override
    public String show() {
        return "Siamese{species='" + species() + "', animalClass='" + animalClass() + "', breed='" + breed()
                + "', name='" + name + "', age=" + age + "}";
    }
}

final class Persian extends Cat {
    private final String name;
    private final int age;

    Persian(String name, int age) {
        super("Persian");
        this.name = Validation.requireNonBlank("cat name", name);
        this.age = Validation.requirePositive("cat age", age);
    }

    @Override
    public String show() {
        return "Persian{species='" + species() + "', animalClass='" + animalClass() + "', breed='" + breed()
                + "', name='" + name + "', age=" + age + "}";
    }
}

final class MaineCoon extends Cat {
    private final String name;
    private final int age;

    MaineCoon(String name, int age) {
        super("Maine Coon");
        this.name = Validation.requireNonBlank("cat name", name);
        this.age = Validation.requirePositive("cat age", age);
    }

    @Override
    public String show() {
        return "MaineCoon{species='" + species() + "', animalClass='" + animalClass() + "', breed='" + breed()
                + "', name='" + name + "', age=" + age + "}";
    }
}
