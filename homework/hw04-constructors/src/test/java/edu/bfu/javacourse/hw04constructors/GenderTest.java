package edu.bfu.javacourse.hw04constructors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GenderTest {
    @Test
    void fromTextParsesCaseInsensitiveValues() {
        assertEquals(Gender.MALE, Gender.fromText("male", "gender"));
        assertEquals(Gender.FEMALE, Gender.fromText("FEMALE", "gender"));
        assertEquals(Gender.OTHER, Gender.fromText("Other", "gender"));
    }

    @Test
    void fromTextRejectsBlankAndUnknownValues() {
        assertThrows(ValidationException.class, () -> Gender.fromText(null, "gender"));
        assertThrows(ValidationException.class, () -> Gender.fromText(" ", "gender"));
        assertThrows(ValidationException.class, () -> Gender.fromText("robot", "gender"));
    }
}
