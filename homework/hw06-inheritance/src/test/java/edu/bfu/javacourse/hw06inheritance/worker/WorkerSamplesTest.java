package edu.bfu.javacourse.hw06inheritance.worker;

import edu.bfu.javacourse.hw06inheritance.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WorkerSamplesTest {
    @Test
    void returnsFiveWorkers() {
        assertEquals(5, WorkerSamples.defaults().size());
        assertEquals(
                "Worker{names='Milena Ivanova', salary=1100, experienceYears=4, specialty='janitor'}",
                WorkerSamples.defaults().getFirst().show()
        );
    }

    @Test
    void validatesWorkerFields() {
        assertEquals(
                "Invalid worker names. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Worker(" ", BigDecimal.ONE, 1, "specialty")).getMessage()
        );
        assertEquals(
                "Invalid salary. Expected zero or a positive decimal value.",
                assertThrows(ValidationException.class, () -> new Worker("X", new BigDecimal("-1"), 1, "specialty")).getMessage()
        );
        assertEquals(
                "Invalid experience years value '-1'. Expected zero or a positive integer.",
                assertThrows(ValidationException.class, () -> new Worker("X", BigDecimal.ONE, -1, "specialty")).getMessage()
        );
        assertEquals(
                "Invalid specialty. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Worker("X", BigDecimal.ONE, 1, " ")).getMessage()
        );
    }
}
