package edu.bfu.javacourse.hw04constructors.task08;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class LaptopTest {
    @Test
    void constructorAndGettersStoreValues() {
        Laptop laptop = new Laptop(16, 3.2, "Ryzen 7", "RTX 4060");

        assertAll(
                () -> assertEquals(16, laptop.getRam()),
                () -> assertEquals(3.2, laptop.getCpuClock()),
                () -> assertEquals("Ryzen 7", laptop.getCpuModel()),
                () -> assertEquals("RTX 4060", laptop.getGpuModel()));
    }

    @Test
    void copyConstructorCreatesIndependentLaptop() {
        Laptop original = new Laptop(8, 2.8, "Intel i5", "Iris Xe");
        Laptop copy = new Laptop(original);

        original.setRam(32);
        original.setCpuClock(4.0);
        original.setCpuModel("Intel i9");
        original.setGpuModel("RTX 4070");

        assertAll(
                () -> assertEquals(8, copy.getRam()),
                () -> assertEquals(2.8, copy.getCpuClock()),
                () -> assertEquals("Intel i5", copy.getCpuModel()),
                () -> assertEquals("Iris Xe", copy.getGpuModel()));
    }

    @Test
    void settersUpdateAllFields() {
        Laptop laptop = new Laptop(8, 2.5, "Intel i3", "UHD");

        laptop.setRam(16);
        laptop.setCpuClock(3.5);
        laptop.setCpuModel("Intel i7");
        laptop.setGpuModel("RTX 3050");

        assertAll(
                () -> assertEquals(16, laptop.getRam()),
                () -> assertEquals(3.5, laptop.getCpuClock()),
                () -> assertEquals("Intel i7", laptop.getCpuModel()),
                () -> assertEquals("RTX 3050", laptop.getGpuModel()));
    }

    @Test
    void comparePriorityToPrefersRamThenCpuClock() {
        Laptop ramWinner = new Laptop(32, 2.1, "CPU A", "GPU A");
        Laptop cpuWinner = new Laptop(16, 4.2, "CPU B", "GPU B");
        Laptop sameRamSlowerCpu = new Laptop(16, 3.5, "CPU C", "GPU C");
        Laptop sameSpecs = new Laptop(16, 4.2, "CPU D", "GPU D");

        assertAll(
                () -> assertTrue(ramWinner.comparePriorityTo(cpuWinner) > 0),
                () -> assertTrue(cpuWinner.comparePriorityTo(ramWinner) < 0),
                () -> assertTrue(cpuWinner.comparePriorityTo(sameRamSlowerCpu) > 0),
                () -> assertEquals(0, cpuWinner.comparePriorityTo(sameSpecs)));
    }

    @Test
    void rejectsInvalidValuesAndNullUsage() {
        Laptop laptop = new Laptop(8, 2.5, "Intel i3", "UHD");

        assertAll(
                () -> assertThrows(ValidationException.class, () -> new Laptop(0, 2.0, "CPU", "GPU")),
                () -> assertThrows(ValidationException.class, () -> new Laptop(8, 0.0, "CPU", "GPU")),
                () -> assertThrows(ValidationException.class, () -> new Laptop(8, Double.NaN, "CPU", "GPU")),
                () -> assertThrows(ValidationException.class, () -> new Laptop(8, 2.0, null, "GPU")),
                () -> assertThrows(ValidationException.class, () -> new Laptop(8, 2.0, " ", "GPU")),
                () -> assertThrows(ValidationException.class, () -> laptop.setGpuModel(" ")),
                () -> assertThrows(NullPointerException.class, () -> new Laptop((Laptop) null)),
                () -> assertThrows(NullPointerException.class, () -> laptop.comparePriorityTo(null)));
    }
}
