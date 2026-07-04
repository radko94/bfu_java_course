package edu.bfu.javacourse.hw04constructors.task10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class ShipTest {
    @Test
    void printReturnsAllFields() {
        Ship ship = new Ship("Cargo", 25000.0, 180.5, "Containers", "Oceanic");

        assertEquals(
                "Ship[type=Cargo, weight=25000.0, length=180.5, cargoType=Containers, companyName=Oceanic]",
                ship.print());
    }

    @Test
    void constructorRejectsInvalidValues() {
        assertThrows(ValidationException.class, () -> new Ship(" ", 25000.0, 180.5, "Containers", "Oceanic"));
        assertThrows(ValidationException.class, () -> new Ship("Cargo", -1.0, 180.5, "Containers", "Oceanic"));
        assertThrows(ValidationException.class, () -> new Ship("Cargo", Double.NaN, 180.5, "Containers", "Oceanic"));
        assertThrows(ValidationException.class, () -> new Ship("Cargo", 25000.0, 0.0, "Containers", "Oceanic"));
        assertThrows(ValidationException.class, () -> new Ship("Cargo", 25000.0, 180.5, null, "Oceanic"));
        assertThrows(ValidationException.class, () -> new Ship("Cargo", 25000.0, 180.5, "Containers", ""));
    }
}
