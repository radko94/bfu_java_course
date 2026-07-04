package edu.bfu.javacourse.hw08fileio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.StringWriter;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Hw08FileIoCliTest {

    private final Hw08FileIoCli cli = new Hw08FileIoCli();

    @Test
    void rootCommandPrintsHelpToStdout() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[0], out, err);

        assertEquals(0, exitCode);
        assertTrue(out.toString().contains("task01-register"));
        assertEquals("", err.toString());
    }

    @Test
    void task01RegisterAndLoginSucceed(@TempDir Path tempDir) {
        StringWriter registerOut = new StringWriter();
        StringWriter registerErr = new StringWriter();

        int registerCode = cli.execute(
            new String[]{
                "task01-register",
                "--store-dir", tempDir.toString(),
                "--username", "maria",
                "--password", "secret"
            },
            registerOut,
            registerErr
        );

        StringWriter loginOut = new StringWriter();
        StringWriter loginErr = new StringWriter();
        int loginCode = cli.execute(
            new String[]{
                "task01-login",
                "--store-dir", tempDir.toString(),
                "--username", "maria",
                "--password", "secret"
            },
            loginOut,
            loginErr
        );

        assertEquals(0, registerCode);
        assertEquals("Registration successful.\n", registerOut.toString());
        assertEquals("", registerErr.toString());
        assertEquals(0, loginCode);
        assertEquals("Login successful.\n", loginOut.toString());
        assertEquals("", loginErr.toString());
    }

    @Test
    void task01ReportsMissingUser(@TempDir Path tempDir) {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(
            new String[]{
                "task01-login",
                "--store-dir", tempDir.toString(),
                "--username", "missing",
                "--password", "secret"
            },
            out,
            err
        );

        assertEquals(2, exitCode);
        assertEquals("", out.toString());
        assertEquals(
            "User file for 'missing' was not found. Register this user before attempting login.\n",
            err.toString()
        );
    }

    @Test
    void cliReportsParameterErrorsToStderr() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[]{"task01-register", "--username", "maria"}, out, err);

        assertEquals(2, exitCode);
        assertEquals("", out.toString());
        assertTrue(err.toString().contains("Missing required option") || err.toString().contains("Missing required options"));
    }

    @Test
    void task02RegisterAndLoginSucceed(@TempDir Path tempDir) {
        StringWriter registerOut = new StringWriter();
        StringWriter registerErr = new StringWriter();

        int registerCode = cli.execute(
            new String[]{
                "task02-register",
                "--store-dir", tempDir.toString(),
                "--nickname", "ivan",
                "--password", "pass123"
            },
            registerOut,
            registerErr
        );

        StringWriter loginOut = new StringWriter();
        StringWriter loginErr = new StringWriter();
        int loginCode = cli.execute(
            new String[]{
                "task02-login",
                "--store-dir", tempDir.toString(),
                "--nickname", "ivan",
                "--password", "pass123"
            },
            loginOut,
            loginErr
        );

        assertEquals(0, registerCode);
        assertEquals("Serialized registration successful.\n", registerOut.toString());
        assertEquals("", registerErr.toString());
        assertEquals(0, loginCode);
        assertEquals("Serialized login successful.\n", loginOut.toString());
        assertEquals("", loginErr.toString());
    }

    @Test
    void task03WritesAndReadsArchivedStudent(@TempDir Path tempDir) {
        Path file = tempDir.resolve("student.bin");
        StringWriter writeOut = new StringWriter();
        StringWriter writeErr = new StringWriter();

        int writeCode = cli.execute(
            new String[]{
                "task03-write-student",
                "--output", file.toString(),
                "--name", "Maria Petrova",
                "--age", "20",
                "--grade", "5.75",
                "--gender", "female"
            },
            writeOut,
            writeErr
        );

        StringWriter readOut = new StringWriter();
        StringWriter readErr = new StringWriter();
        int readCode = cli.execute(new String[]{"task03-read", file.toString()}, readOut, readErr);

        assertEquals(0, writeCode);
        assertEquals("Archived student written to " + file + ".\n", writeOut.toString());
        assertEquals("", writeErr.toString());
        assertEquals(0, readCode);
        assertEquals(
            "ArchivedStudent{name='Maria Petrova', age=20, grade=5.75, gender='female'}\n",
            readOut.toString()
        );
        assertEquals("", readErr.toString());
    }

    @Test
    void task03WritesAndReadsArchivedPoint(@TempDir Path tempDir) {
        Path file = tempDir.resolve("point.bin");
        StringWriter writeOut = new StringWriter();
        StringWriter writeErr = new StringWriter();

        int writeCode = cli.execute(
            new String[]{
                "task03-write-point",
                "--output", file.toString(),
                "--x", "3.5",
                "--y", "-2.25"
            },
            writeOut,
            writeErr
        );

        StringWriter readOut = new StringWriter();
        StringWriter readErr = new StringWriter();
        int readCode = cli.execute(new String[]{"task03-read", file.toString()}, readOut, readErr);

        assertEquals(0, writeCode);
        assertEquals("Archived point written to " + file + ".\n", writeOut.toString());
        assertEquals("", writeErr.toString());
        assertEquals(0, readCode);
        assertEquals("ArchivedPoint{x=3.5, y=-2.25}\n", readOut.toString());
        assertEquals("", readErr.toString());
    }

    @Test
    void task03WritesAndReadsArchivedTime(@TempDir Path tempDir) {
        Path file = tempDir.resolve("time.bin");
        StringWriter writeOut = new StringWriter();
        StringWriter writeErr = new StringWriter();

        int writeCode = cli.execute(
            new String[]{
                "task03-write-time",
                "--output", file.toString(),
                "--hour", "12",
                "--minute", "30",
                "--second", "45",
                "--millisecond", "120"
            },
            writeOut,
            writeErr
        );

        StringWriter readOut = new StringWriter();
        StringWriter readErr = new StringWriter();
        int readCode = cli.execute(new String[]{"task03-read", file.toString()}, readOut, readErr);

        assertEquals(0, writeCode);
        assertEquals("Archived time written to " + file + ".\n", writeOut.toString());
        assertEquals("", writeErr.toString());
        assertEquals(0, readCode);
        assertEquals(
            "ArchivedTime{hour=12, minute=30, second=45, millisecond=120}\n",
            readOut.toString()
        );
        assertEquals("", readErr.toString());
    }

    @Test
    void task03ReportsInvalidTimeValue(@TempDir Path tempDir) {
        Path file = tempDir.resolve("time.bin");
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(
            new String[]{
                "task03-write-time",
                "--output", file.toString(),
                "--hour", "25",
                "--minute", "0",
                "--second", "0",
                "--millisecond", "0"
            },
            out,
            err
        );

        assertEquals(2, exitCode);
        assertEquals("", out.toString());
        assertEquals("Invalid hour value '25'. Expected a value from 0 to 23.\n", err.toString());
    }

    @Test
    void cliReportsRuntimeFailuresToStderr(@TempDir Path tempDir) throws Exception {
        Path blockingFile = tempDir.resolve("not-a-directory");
        java.nio.file.Files.writeString(blockingFile, "x");
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(
            new String[]{
                "task01-register",
                "--store-dir", blockingFile.toString(),
                "--username", "maria",
                "--password", "secret"
            },
            out,
            err
        );

        assertEquals(1, exitCode);
        assertEquals("", out.toString());
        assertTrue(err.toString().startsWith("Runtime failure: "));
    }
}
