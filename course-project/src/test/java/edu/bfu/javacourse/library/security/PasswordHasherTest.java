package edu.bfu.javacourse.library.security;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.security.SecureRandom;
import org.junit.jupiter.api.Test;

class PasswordHasherTest {

    private final PasswordHasher hasher = new PasswordHasher(1_000, new SecureRandom());

    @Test
    void hashesWithRandomSaltAndVerifiesWithoutPlaintextStorage() {
        char[] password = "Password1".toCharArray();
        String first = hasher.hash(password);
        String second = hasher.hash(password);

        assertNotEquals(first, second);
        assertFalse(first.contains("Password1"));
        assertTrue(hasher.matches(password, first));
        assertFalse(hasher.matches("WrongPassword1".toCharArray(), first));
    }

    @Test
    void rejectsMalformedStoredHashes() {
        assertFalse(hasher.matches("Password1".toCharArray(), null));
        assertFalse(hasher.matches("Password1".toCharArray(), "plaintext"));
        assertFalse(hasher.matches(
            "Password1".toCharArray(),
            "pbkdf2-sha256$0$bad$bad"
        ));
        assertFalse(hasher.matches(
            "Password1".toCharArray(),
            "pbkdf2-sha256$1000$c2hvcnQ$c2hvcnQ"
        ));
    }

    @Test
    void validatesIterationConfiguration() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new PasswordHasher(0, new SecureRandom())
        );
    }
}
