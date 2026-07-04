package edu.bfu.javacourse.hw06inheritance.planet;

import edu.bfu.javacourse.hw06inheritance.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PlanetCatalogTest {
    @Test
    void returnsEightPlanets() {
        assertEquals(8, PlanetCatalog.solarSystem().size());
        assertEquals(
                "Planet{name='Mercury', diameterKm=4879.0, massKg=3.3011E23, type='terrestrial'}",
                PlanetCatalog.solarSystem().getFirst().show()
        );
    }

    @Test
    void validatesPlanetFields() {
        assertEquals(
                "Invalid planet name. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Planet(" ", 1.0d, 1.0d, "type")).getMessage()
        );
        assertEquals(
                "Invalid planet diameter value '0.0'. Expected a positive number.",
                assertThrows(ValidationException.class, () -> new Planet("X", 0.0d, 1.0d, "type")).getMessage()
        );
        assertEquals(
                "Invalid planet mass value '0.0'. Expected a positive number.",
                assertThrows(ValidationException.class, () -> new Planet("X", 1.0d, 0.0d, "type")).getMessage()
        );
        assertEquals(
                "Invalid planet type. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Planet("X", 1.0d, 1.0d, " ")).getMessage()
        );
    }
}
