package edu.bfu.javacourse.library.persistence;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.bfu.javacourse.library.LibraryException;
import edu.bfu.javacourse.library.model.User;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class RepositoryFailureTest {

    @TempDir
    Path temporaryDirectory;

    @Test
    void rejectsMalformedUserIndexes() throws Exception {
        UserRepository repository = new UserRepository(temporaryDirectory);
        repository.initialize();
        Files.writeString(temporaryDirectory.resolve("users.txt"), "not-a-valid-entry");

        LibraryException exception = assertThrows(
            LibraryException.class,
            () -> repository.findByUsername("alice")
        );
        assertTrue(exception.getMessage().contains("Invalid user index entry"));
    }

    @Test
    void rejectsUnexpectedSerializedTypes() throws Exception {
        UUID id = UUID.fromString("12345678-1234-1234-1234-123456789abc");
        UserRepository repository = new UserRepository(temporaryDirectory);
        repository.initialize();
        Files.writeString(temporaryDirectory.resolve("users.txt"), id + ",alice");

        Path userFile = temporaryDirectory.resolve("users").resolve(id + ".ser");
        try (ObjectOutputStream output = new ObjectOutputStream(Files.newOutputStream(userFile))) {
            output.writeObject("not a user");
        }

        LibraryException exception = assertThrows(
            LibraryException.class,
            () -> repository.findById(id)
        );
        assertTrue(exception.getMessage().contains("Expected User data"));
    }

    @Test
    void detectsMismatchedSerializedIdentifiers() {
        UUID expected = UUID.fromString("12345678-1234-1234-1234-123456789abc");
        UUID stored = UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
        UserRepository repository = new UserRepository(temporaryDirectory);
        repository.initialize();
        SerializationSupport.write(
            temporaryDirectory.resolve("users").resolve(expected + ".ser"),
            new User(
                stored,
                "alice",
                "alice@example.com",
                "hash",
                LocalDate.of(2026, 7, 4),
                BigDecimal.ZERO
            )
        );

        LibraryException exception = assertThrows(
            LibraryException.class,
            () -> repository.findById(expected)
        );
        assertTrue(exception.getMessage().contains("does not match its filename"));
    }

    @Test
    void rejectsMalformedCatalogueEntries() throws Exception {
        BookRepository repository = new BookRepository(temporaryDirectory);
        repository.initialize();
        Files.writeString(temporaryDirectory.resolve("catalogue.txt"), "bad catalogue line");

        LibraryException exception = assertThrows(
            LibraryException.class,
            () -> repository.findByTitle("anything")
        );
        assertTrue(exception.getMessage().contains("Invalid catalogue entry"));
    }
}
