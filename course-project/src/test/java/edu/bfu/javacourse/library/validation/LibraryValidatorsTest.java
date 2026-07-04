package edu.bfu.javacourse.library.validation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.bfu.javacourse.library.LibraryException;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LibraryValidatorsTest {

    @Test
    void validatesAndNormalizesSupportedValues() {
        assertEquals("alice.smith", LibraryValidators.username(" alice.smith "));
        assertEquals("alice@example.com", LibraryValidators.email(" alice@example.com "));
        assertEquals("A  mixed title", LibraryValidators.title(" A  mixed title "));
        assertEquals("a mixed title", LibraryValidators.normalizeKey(" A   Mixed TITLE "));
        assertEquals(new BigDecimal("12.50"), LibraryValidators.positiveAmount("12.5"));
        assertEquals("0134685997", LibraryValidators.isbn("0-13-468599-7"));
        assertEquals("9780134685991", LibraryValidators.isbn("978-0-13-468599-1"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "a", "has space", "contains,comma"})
    void rejectsInvalidUsernames(String username) {
        LibraryException exception = assertThrows(
            LibraryException.class,
            () -> LibraryValidators.username(username)
        );
        assertTrue(exception.getMessage().contains("Invalid username"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "name", "@example.com", "name@"})
    void rejectsInvalidEmailAddresses(String email) {
        assertThrows(LibraryException.class, () -> LibraryValidators.email(email));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "0", "-1", "1.001", "1000000.01", "not-money"})
    void rejectsInvalidDepositAmounts(String amount) {
        assertThrows(LibraryException.class, () -> LibraryValidators.positiveAmount(amount));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0134685998", "9780134685992", "abc", "123456789"})
    void rejectsInvalidIsbnValues(String isbn) {
        assertThrows(LibraryException.class, () -> LibraryValidators.isbn(isbn));
    }

    @Test
    void enforcesThePasswordPolicy() {
        LibraryValidators.password("Password1".toCharArray());
        assertThrows(
            LibraryException.class,
            () -> LibraryValidators.password("short1".toCharArray())
        );
        assertThrows(
            LibraryException.class,
            () -> LibraryValidators.password("onlyletters".toCharArray())
        );
        assertThrows(
            LibraryException.class,
            () -> LibraryValidators.password("12345678".toCharArray())
        );
    }

    @Test
    void rejectsMultilineIndexFields() {
        assertThrows(
            LibraryException.class,
            () -> LibraryValidators.title("First line\nSecond line")
        );
        assertThrows(
            LibraryException.class,
            () -> LibraryValidators.author("First line\rSecond line")
        );
    }
}
