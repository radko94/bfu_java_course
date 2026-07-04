package edu.bfu.javacourse.hw07multilevelinheritance.vessel;

import edu.bfu.javacourse.hw07multilevelinheritance.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VesselSamplesTest {
    @Test
    void returnsCargoAndPassengerShips() {
        assertEquals(2, VesselSamples.defaults().size());
        assertEquals("Vessel{type='ship'}", new Vessel("ship").show());
        assertEquals("Vessel{type='generic ship'}", new Ship("generic ship").show());
        assertEquals(
                "CargoShip{type='cargo ship', company='Black Sea Cargo', volume=12000, name='Burgas Trader'}",
                VesselSamples.defaults().getFirst().show()
        );
    }

    @Test
    void validatesVesselHierarchyFields() {
        assertEquals(
                "Invalid vessel type. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Vessel(" ")).getMessage()
        );
        assertEquals(
                "Invalid company. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new CargoShip("cargo ship", " ", 1, "Name")).getMessage()
        );
        assertEquals(
                "Invalid volume value '0'. Expected a positive integer.",
                assertThrows(ValidationException.class, () -> new PassengerShip("passenger ship", "Co", 0, "Name")).getMessage()
        );
        assertEquals(
                "Invalid ship name. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new PassengerShip("passenger ship", "Co", 1, " ")).getMessage()
        );
    }
}
