package edu.bfu.javacourse.hw04constructors.task11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw04constructors.Gender;
import edu.bfu.javacourse.hw04constructors.ValidationException;
import org.junit.jupiter.api.Test;

class UserTest {
    @Test
    void printReturnsAllFields() {
        User user = new User("alex", "secret", "2026-07-02", Gender.MALE);

        assertEquals(
                "User[userName=alex, password=secret, registrationDate=2026-07-02, gender=MALE]",
                user.print());
    }

    @Test
    void constructorRejectsInvalidValues() {
        assertThrows(ValidationException.class, () -> new User(null, "secret", "2026-07-02", Gender.MALE));
        assertThrows(ValidationException.class, () -> new User(" ", "secret", "2026-07-02", Gender.MALE));
        assertThrows(ValidationException.class, () -> new User("alex", "", "2026-07-02", Gender.MALE));
        assertThrows(ValidationException.class, () -> new User("alex", "secret", " ", Gender.MALE));
        assertThrows(NullPointerException.class, () -> new User("alex", "secret", "2026-07-02", null));
    }
}
