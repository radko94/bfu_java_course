package edu.bfu.javacourse.hw00basics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Hw00BasicsCliTest {
    @ParameterizedTest
    @CsvSource({
            "task01,27.920827186959386",
            "task02,23.614487239975006",
            "task03,-0.08507354456675305",
            "task04,0.0003496618511117351",
            "task05,0.16666666666666669",
            "task06,false",
            "task07,false",
            "task08,true",
            "task09,false"
    })
    void runsTheExpressionCommands(String commandName, String expectedOutput) {
        CliResult result = execute(commandName);

        assertEquals(0, result.exitCode());
        assertEquals(expectedOutput + System.lineSeparator(), result.stdout());
        assertEquals("", result.stderr());
    }

    @Test
    void runsCommandsWithArguments() {
        assertEquals("28" + System.lineSeparator(), execute("task10", "2").stdout());
        assertEquals("3.205429864253394" + System.lineSeparator(), execute("task11", "5").stdout());
        assertEquals("0" + System.lineSeparator(), execute("task12", "5").stdout());
        assertEquals("2" + System.lineSeparator(), execute("task13", "-15").stdout());
        assertEquals("1,2,3" + System.lineSeparator(), execute("task14", "10").stdout());
        assertEquals("1,2,3,4,5,6,7,8,9" + System.lineSeparator(), execute("task15", "17").stdout());
        assertEquals(
                "*"
                        + System.lineSeparator()
                        + "* *"
                        + System.lineSeparator()
                        + "*  *"
                        + System.lineSeparator()
                        + "****"
                        + System.lineSeparator(),
                execute("task16", "--symbol", "*", "4").stdout()
        );
    }

    @Test
    void printsUsageWhenNoSubcommandIsProvided() {
        CliResult result = execute();

        assertEquals(2, result.exitCode());
        assertTrue(result.stdout().contains("Usage: hw00-basics"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpOnDemand() {
        CliResult result = execute("--help");

        assertEquals(0, result.exitCode());
        assertTrue(result.stdout().contains("task16"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpfulMessagesForParameterErrors() {
        CliResult invalidSubcommandResult = execute("missing");
        CliResult missingArgumentResult = execute("task10");

        assertEquals(2, invalidSubcommandResult.exitCode());
        assertTrue(invalidSubcommandResult.stderr().contains("Command error:"));
        assertTrue(invalidSubcommandResult.stderr().contains("Use '--help'"));

        assertEquals(2, missingArgumentResult.exitCode());
        assertTrue(missingArgumentResult.stderr().contains("Command error:"));
        assertTrue(missingArgumentResult.stderr().contains("Missing required parameter"));
    }

    @Test
    void printsHelpfulMessagesForValidationErrors() {
        CliResult invalidMonth = execute("task10", "13");
        CliResult invalidType = execute("task11", "abc");
        CliResult invalidSymbol = execute("task16", "--symbol", "ab", "4");

        assertEquals(2, invalidMonth.exitCode());
        assertEquals("Invalid month value '13'. Expected an integer from 1 to 12." + System.lineSeparator(), invalidMonth.stderr());

        assertEquals(2, invalidType.exitCode());
        assertEquals("Invalid n value 'abc'. Expected an integer." + System.lineSeparator(), invalidType.stderr());

        assertEquals(2, invalidSymbol.exitCode());
        assertEquals(
                "Invalid symbol value 'ab'. Expected a single non-whitespace character." + System.lineSeparator(),
                invalidSymbol.stderr()
        );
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

        int exitCode = Hw00BasicsCli.execute(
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

    private static CliResult execute(String... args) {
        StringWriter stdout = new StringWriter();
        StringWriter stderr = new StringWriter();
        int exitCode = Hw00BasicsCli.execute(
                args,
                new PrintWriter(stdout, true),
                new PrintWriter(stderr, true)
        );
        return new CliResult(exitCode, stdout.toString(), stderr.toString());
    }

    private record CliResult(int exitCode, String stdout, String stderr) {
    }
}
