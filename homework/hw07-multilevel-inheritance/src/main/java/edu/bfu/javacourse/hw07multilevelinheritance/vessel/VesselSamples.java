package edu.bfu.javacourse.hw07multilevelinheritance.vessel;

import edu.bfu.javacourse.hw07multilevelinheritance.Validation;

import java.util.List;

public final class VesselSamples {
    private VesselSamples() {
    }

    public static List<Vessel> defaults() {
        return List.of(
                new CargoShip("cargo ship", "Black Sea Cargo", 12000, "Burgas Trader"),
                new PassengerShip("passenger ship", "Blue Danube Cruises", 850, "Sea Harmony")
        );
    }
}

class Ship extends Vessel {
    Ship(String type) {
        super(type);
    }
}

final class CargoShip extends Ship {
    private final String company;
    private final int volume;
    private final String name;

    CargoShip(String type, String company, int volume, String name) {
        super(type);
        this.company = Validation.requireNonBlank("company", company);
        this.volume = Validation.requirePositive("volume", volume);
        this.name = Validation.requireNonBlank("ship name", name);
    }

    @Override
    public String show() {
        return "CargoShip{type='" + type() + "', company='" + company + "', volume=" + volume + ", name='" + name + "'}";
    }
}

final class PassengerShip extends Ship {
    private final String company;
    private final int volume;
    private final String name;

    PassengerShip(String type, String company, int volume, String name) {
        super(type);
        this.company = Validation.requireNonBlank("company", company);
        this.volume = Validation.requirePositive("volume", volume);
        this.name = Validation.requireNonBlank("ship name", name);
    }

    @Override
    public String show() {
        return "PassengerShip{type='" + type() + "', company='" + company + "', volume=" + volume + ", name='" + name + "'}";
    }
}
