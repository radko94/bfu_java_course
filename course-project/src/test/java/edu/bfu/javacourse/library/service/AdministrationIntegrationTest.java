package edu.bfu.javacourse.library.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.bfu.javacourse.library.LibraryException;
import edu.bfu.javacourse.library.model.Book;
import edu.bfu.javacourse.library.model.User;
import edu.bfu.javacourse.library.persistence.AdminRepository;
import edu.bfu.javacourse.library.persistence.BookRepository;
import edu.bfu.javacourse.library.persistence.UserRepository;
import edu.bfu.javacourse.library.security.PasswordHasher;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class AdministrationIntegrationTest {

    private static final UUID USER_ID = UUID.fromString("12345678-1234-1234-1234-123456789abc");
    private static final String ISBN = "9780134685991";

    @TempDir
    Path temporaryDirectory;

    Administration administration;

    @BeforeEach
    void setUp() {
        administration = createAdministration(temporaryDirectory);
        administration.initialize();
    }

    @Test
    void registersSerializesAndAuthenticatesUsers() throws Exception {
        User registered = administration.registerUser(
            "alice",
            "alice@example.com",
            "Password1".toCharArray()
        );

        assertEquals(USER_ID, registered.id());
        assertEquals("2026-07-04", registered.registrationDate().toString());
        assertEquals(new BigDecimal("0.00"), registered.deposit());
        assertFalse(registered.passwordHash().contains("Password1"));
        assertTrue(Files.exists(temporaryDirectory.resolve("users").resolve(USER_ID + ".ser")));
        assertEquals(
            List.of(USER_ID + ",alice"),
            Files.readAllLines(temporaryDirectory.resolve("users.txt"), StandardCharsets.UTF_8)
        );

        User authenticated = administration.authenticateUser(
            "ALICE",
            "Password1".toCharArray()
        );
        assertEquals(USER_ID, authenticated.id());
        assertThrows(
            LibraryException.class,
            () -> administration.authenticateUser("alice", "wrong".toCharArray())
        );
        assertThrows(
            LibraryException.class,
            () -> administration.registerUser(
                "Alice",
                "other@example.com",
                "Password2".toCharArray()
            )
        );
    }

    @Test
    void persistsDepositsAndRejectsInvalidAmounts() {
        administration.registerUser("alice", "alice@example.com", "Password1".toCharArray());

        assertEquals(new BigDecimal("10.50"), administration.deposit(USER_ID, "10.5"));
        assertEquals(
            new BigDecimal("10.50"),
            administration.authenticateUser("alice", "Password1".toCharArray()).deposit()
        );
        assertThrows(LibraryException.class, () -> administration.deposit(USER_ID, "-1"));
    }

    @Test
    void createsAndAuthenticatesAdministrators() {
        administration.registerAdministrator("admin", "AdminPass1".toCharArray());
        administration.authenticateAdministrator("ADMIN", "AdminPass1".toCharArray());

        assertThrows(
            LibraryException.class,
            () -> administration.authenticateAdministrator("admin", "wrong".toCharArray())
        );
        assertThrows(
            LibraryException.class,
            () -> administration.registerAdministrator("admin", "OtherPass1".toCharArray())
        );
    }

    @Test
    void addsSearchesAndDeletesBooksUsingNormalizedTitles() {
        Book first = administration.addBook(
            "Effective Java",
            "Joshua Bloch",
            "First content",
            ISBN
        );
        Book second = administration.addBook(
            "Effective   Java",
            "Another Author",
            "Second content",
            "9780132350884"
        );

        assertEquals(List.of(first, second), administration.searchBooks(" effective java "));
        assertThrows(
            LibraryException.class,
            () -> administration.addBook(
                "Duplicate",
                "Author",
                "Content",
                ISBN
            )
        );

        administration.deleteBook(ISBN);
        assertEquals(List.of(second), administration.searchBooks("Effective Java"));
        assertThrows(LibraryException.class, () -> administration.deleteBook(ISBN));
    }

    @Test
    void rentsBooksAndPersistsTheRemainingDeposit() {
        administration.registerUser("alice", "alice@example.com", "Password1".toCharArray());
        administration.addBook("Effective Java", "Joshua Bloch", "Book body", ISBN);
        administration.deposit(USER_ID, "2.00");

        RentalResult result = administration.rentBook(USER_ID, ISBN);
        assertEquals("Book body", result.book().content());
        assertEquals(new BigDecimal("0.00"), result.remainingDeposit());
        assertThrows(
            LibraryException.class,
            () -> administration.rentBook(USER_ID, ISBN)
        );
    }

    public static Administration createAdministration(Path dataDirectory) {
        return new Administration(
            new UserRepository(dataDirectory),
            new BookRepository(dataDirectory),
            new AdminRepository(dataDirectory),
            new PasswordHasher(1_000, new SecureRandom()),
            Clock.fixed(Instant.parse("2026-07-04T10:15:30Z"), ZoneOffset.UTC),
            () -> USER_ID
        );
    }
}
