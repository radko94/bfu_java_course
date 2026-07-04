package edu.bfu.javacourse.hw05arraylist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.StringWriter;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ExecutionException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import picocli.CommandLine;

class Hw05ArrayListSupportTest {

    private final Hw05ArrayListCli cli = new Hw05ArrayListCli();

    @Test
    void formatsEmptyAndPopulatedLists() {
        assertEquals("{}", OutputFormats.formatList(java.util.List.of()));
        assertEquals("{1,two,3}", OutputFormats.formatList(java.util.List.of(1, "two", 3)));
    }

    @Test
    void validationExceptionPreservesCause() {
        IllegalArgumentException cause = new IllegalArgumentException("bad");
        ValidationException exception = new ValidationException("message", cause);

        assertEquals("message", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void cliReportsParameterErrorsToStandardError() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[]{"task04", "--value", "2"}, out, err);

        assertEquals(2, exitCode);
        assertEquals("", out.toString());
        assertEquals("Missing required option: '--list=<rawList>'\n", err.toString());
    }

    @Test
    void cliReportsUnexpectedRuntimeFailures() {
        StringWriter err = new StringWriter();
        Writer failingWriter = new Writer() {
            @Override
            public void write(char[] cbuf, int off, int len) {
                throw new RuntimeException("synthetic failure");
            }

            @Override
            public void flush() {
            }

            @Override
            public void close() {
            }
        };

        int exitCode = cli.execute(new String[]{"task02", "3"}, failingWriter, err);

        assertEquals(1, exitCode);
        assertEquals("Runtime failure: synthetic failure\n", err.toString());
    }

    @Test
    void cliUnwrapsCheckedExecutionFailures(@TempDir Path tempDir) throws Exception {
        Path directory = Files.createDirectory(tempDir.resolve("books-dir"));
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[]{"task06", "--books", directory.toString()}, out, err);

        assertEquals(1, exitCode);
        assertEquals("", out.toString());
        assertTrue(err.toString().startsWith("Runtime failure: "));
    }

    @Test
    void executionExceptionHandlerUnwrapsValidationCause() throws Exception {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();
        CommandLine commandLine = CliSupport.createCommandLine(new Hw05ArrayListCli(), out, err);

        int exitCode = commandLine.getExecutionExceptionHandler().handleExecutionException(
            new ExecutionException(new ValidationException("wrapped validation")),
            commandLine,
            null
        );

        assertEquals(2, exitCode);
        assertEquals("wrapped validation\n", err.toString());
    }
}
