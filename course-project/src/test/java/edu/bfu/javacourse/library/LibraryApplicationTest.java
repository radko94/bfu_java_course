package edu.bfu.javacourse.library;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.bfu.javacourse.library.service.Administration;
import edu.bfu.javacourse.library.service.AdministrationIntegrationTest;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class LibraryApplicationTest {

    @TempDir
    Path temporaryDirectory;

    @Test
    void printsHelpWithoutCreatingRuntimeData() {
        Result result = run(new String[] {"--help"}, "");

        assertEquals(0, result.exitCode());
        assertTrue(result.out().contains("Usage: java -jar virtual-library.jar"));
        assertEquals("", result.err());
    }

    @Test
    void rejectsUnknownAndIncompleteStartupOptions() {
        Result unknown = run(new String[] {"--unknown"}, "");
        Result missing = run(new String[] {"--data-dir"}, "");

        assertEquals(2, unknown.exitCode());
        assertTrue(unknown.err().contains("Unknown startup option"));
        assertEquals(2, missing.exitCode());
        assertTrue(missing.err().contains("Missing value for --data-dir"));
    }

    @Test
    void exitsFromTheMainMenuAndHandlesClosedInput() {
        Result normal = run(dataArgs(), "4\n");
        Result closed = run(dataArgs(), "");

        assertEquals(0, normal.exitCode());
        assertTrue(normal.out().contains("Goodbye."));
        assertEquals(0, closed.exitCode());
        assertTrue(closed.out().contains("Input closed. Goodbye."));
    }

    @Test
    void runsRegistrationLoginAndDepositFlow() {
        Result result = run(
            dataArgs(),
            """
            3
            alice
            alice@example.com
            Password1
            alice
            Password1
            1
            10.50
            3
            4
            """
        );

        assertEquals(0, result.exitCode());
        assertTrue(result.out().contains("Registration successful"));
        assertTrue(result.out().contains("User login successful"));
        assertTrue(result.out().contains("Current deposit: 10.50"));
        assertEquals("", result.err());
    }

    @Test
    void initializesAdministratorAndRunsBookManagementFlow() {
        Result initialization = run(
            new String[] {
                "--data-dir", temporaryDirectory.toString(),
                "--init-admin", "admin"
            },
            "AdminPass1\n"
        );
        Result session = run(
            dataArgs(),
            """
            2
            admin
            AdminPass1
            1
            Effective Java
            Joshua Bloch
            Book body
            9780134685991
            2
            9780134685991
            3
            4
            """
        );

        assertEquals(0, initialization.exitCode());
        assertTrue(initialization.out().contains("Administrator 'admin' created."));
        assertEquals(0, session.exitCode());
        assertTrue(session.out().contains("Book added:"));
        assertTrue(session.out().contains("Book deleted."));
        assertEquals("", session.err());
    }

    @Test
    void searchesAndRentsABook() {
        Administration setup = AdministrationIntegrationTest.createAdministration(
            temporaryDirectory
        );
        setup.initialize();
        setup.registerUser("alice", "alice@example.com", "Password1".toCharArray());
        setup.deposit(
            java.util.UUID.fromString("12345678-1234-1234-1234-123456789abc"),
            "2.00"
        );
        setup.addBook(
            "Effective Java",
            "Joshua Bloch",
            "Book body",
            "9780134685991"
        );

        Result result = run(
            dataArgs(),
            """
            1
            alice
            Password1
            2
            effective java
            1
            3
            4
            """
        );

        assertEquals(0, result.exitCode());
        assertTrue(result.out().contains("Rental successful. Remaining deposit: 0.00"));
        assertTrue(result.out().contains("Content:\nBook body"));
        assertEquals("", result.err());
    }

    @Test
    void selectsAmongDuplicateTitlesAndRecoversFromAnInvalidIsbn() {
        Administration setup = AdministrationIntegrationTest.createAdministration(
            temporaryDirectory
        );
        setup.initialize();
        setup.registerUser("alice", "alice@example.com", "Password1".toCharArray());
        setup.addBook(
            "Effective Java",
            "Joshua Bloch",
            "First body",
            "9780134685991"
        );
        setup.addBook(
            "Effective   Java",
            "Another Author",
            "Second body",
            "9780132350884"
        );

        Result result = run(
            dataArgs(),
            """
            1
            alice
            Password1
            2
            effective java
            invalid
            978-0-13-235088-4
            3
            3
            4
            """
        );

        assertEquals(0, result.exitCode());
        assertTrue(result.out().contains("Multiple books matched."));
        assertTrue(result.err().contains("Invalid ISBN value 'invalid'"));
    }

    private Result run(String[] arguments, String input) {
        StringWriter standardOutput = new StringWriter();
        StringWriter standardError = new StringWriter();
        LibraryApplication application = new LibraryApplication(
            AdministrationIntegrationTest::createAdministration
        );
        int exitCode = application.run(
            arguments,
            new StringReader(input),
            new PrintWriter(standardOutput, true),
            new PrintWriter(standardError, true)
        );
        return new Result(exitCode, standardOutput.toString(), standardError.toString());
    }

    private String[] dataArgs() {
        return new String[] {"--data-dir", temporaryDirectory.toString()};
    }

    private record Result(int exitCode, String out, String err) {
    }
}
