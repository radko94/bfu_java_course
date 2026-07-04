package edu.bfu.javacourse.hw06inheritance;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import picocli.CommandLine;
import picocli.CommandLine.ParameterException;

import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.io.Writer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Hw06InheritanceCliTest {
    @ParameterizedTest
    @ValueSource(strings = {"task01", "task02", "task03", "task04"})
    void runsAllTaskCommands(String command) {
        CliResult result = execute(command);

        assertEquals(0, result.exitCode());
        assertTrue(result.stdout().contains("{"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsUsageWhenNoSubcommandIsProvided() {
        CliResult result = execute();

        assertEquals(2, result.exitCode());
        assertTrue(result.stdout().contains("Usage: hw06-inheritance"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpOnDemand() {
        CliResult result = execute("--help");

        assertEquals(0, result.exitCode());
        assertTrue(result.stdout().contains("task04"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpfulMessagesForParameterErrors() {
        CliResult invalidCommand = execute("missing");
        CliResult extraArgument = execute("task01", "extra");

        assertEquals(2, invalidCommand.exitCode());
        assertTrue(invalidCommand.stderr().contains("Command error:"));
        assertTrue(invalidCommand.stderr().contains("Use '--help'"));

        assertEquals(2, extraArgument.exitCode());
        assertTrue(extraArgument.stderr().contains("Unmatched argument"));
    }

    @Test
    void reportsUnexpectedRuntimeErrorsToStandardError() {
        StringWriter stderr = new StringWriter();
        PrintWriter brokenStdout = new PrintWriter(Writer.nullWriter()) {
            @Override
            public void println(String value) {
                throw new RuntimeException("synthetic failure");
            }
        };

        int exitCode = Hw06InheritanceCli.execute(
                new String[]{"task01"},
                brokenStdout,
                new PrintWriter(stderr, true)
        );

        assertEquals(1, exitCode);
        assertEquals(
                "Unexpected runtime error: synthetic failure" + System.lineSeparator(),
                stderr.toString()
        );
    }

    @Test
    void reportsValidationExceptionsToStandardError() throws Exception {
        StringWriter stderr = new StringWriter();
        CommandLine commandLine = new CommandLine(new Hw06InheritanceCli());
        commandLine.setErr(new PrintWriter(stderr, true));

        Method handler = Hw06InheritanceCli.class.getDeclaredMethod(
                "handleExecutionException",
                Exception.class,
                CommandLine.class,
                CommandLine.ParseResult.class
        );
        handler.setAccessible(true);

        int exitCode = (int) handler.invoke(
                null,
                new ValidationException("synthetic validation"),
                commandLine,
                commandLine.parseArgs("task01")
        );

        assertEquals(2, exitCode);
        assertEquals("synthetic validation" + System.lineSeparator(), stderr.toString());
    }

    private static CliResult execute(String... args) {
        StringWriter stdout = new StringWriter();
        StringWriter stderr = new StringWriter();
        int exitCode = Hw06InheritanceCli.execute(
                args,
                new PrintWriter(stdout, true),
                new PrintWriter(stderr, true)
        );
        return new CliResult(exitCode, stdout.toString(), stderr.toString());
    }

    private record CliResult(int exitCode, String stdout, String stderr) {
    }
}
