package edu.bfu.javacourse.hw03classes.task08;

import edu.bfu.javacourse.hw03classes.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LaptopTest {
    @Test
    void comparesByRamBeforeCpuClock() {
        Laptop first = new Laptop(16, 2.8, "Ryzen7", "RTX4060");
        Laptop second = new Laptop(8, 3.6, "CoreI7", "RTX4050");
        Laptop tiedRamLowerCpu = new Laptop(16, 2.4, "Ryzen5", "RTX3050");

        assertEquals(1, Integer.signum(first.compareTo(second)));
        assertEquals(1, Integer.signum(first.compareTo(tiedRamLowerCpu)));
        assertEquals("Laptop[ram=16GB, cpuClock=2.8GHz, cpuModel=Ryzen7, gpuModel=RTX4060]", first.formatForPrint());
    }

    @Test
    void rejectsInvalidLaptopFields() {
        assertEquals(
                "Invalid ram value '0'. Expected an integer greater than 0.",
                assertThrows(ValidationException.class, () -> new Laptop(0, 2.5, "CPU", "GPU")).getMessage()
        );
        assertEquals(
                "Invalid cpuClock value '0'. Expected a decimal number greater than 0.",
                assertThrows(ValidationException.class, () -> new Laptop(8, 0.0, "CPU", "GPU")).getMessage()
        );
        assertEquals(
                "Invalid cpuModel value ' '. Expected a non-blank string.",
                assertThrows(ValidationException.class, () -> new Laptop(8, 2.5, " ", "GPU")).getMessage()
        );
        assertEquals(
                "Invalid gpuModel value 'null'. Expected a non-blank string.",
                assertThrows(ValidationException.class, () -> new Laptop(8, 2.5, "CPU", null)).getMessage()
        );
    }
}
