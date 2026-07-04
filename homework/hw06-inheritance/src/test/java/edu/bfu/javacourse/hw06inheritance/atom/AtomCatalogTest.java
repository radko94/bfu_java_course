package edu.bfu.javacourse.hw06inheritance.atom;

import edu.bfu.javacourse.hw06inheritance.ValidationException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AtomCatalogTest {
    @Test
    void returnsTenElementsWithExpectedFirstAndLastValues() {
        List<Atom> atoms = AtomCatalog.defaultElements();

        assertEquals(10, atoms.size());
        assertEquals("Atom{name='Hydrogen', protons=1, electrons=1}", atoms.getFirst().show());
        assertEquals("Atom{name='Neon', protons=10, electrons=10}", atoms.getLast().show());
        assertEquals("Hydrogen", atoms.getFirst().name());
        assertEquals(1, atoms.getFirst().protonCount());
        assertEquals(1, atoms.getFirst().electronCount());
    }

    @Test
    void validatesBaseAtomFields() {
        assertEquals(
                "Invalid atom name. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Atom(" ", 1, 1)).getMessage()
        );
        assertEquals(
                "Invalid proton count value '-1'. Expected zero or a positive integer.",
                assertThrows(ValidationException.class, () -> new Atom("X", -1, 1)).getMessage()
        );
        assertEquals(
                "Invalid electron count value '-1'. Expected zero or a positive integer.",
                assertThrows(ValidationException.class, () -> new Atom("X", 1, -1)).getMessage()
        );
    }
}
