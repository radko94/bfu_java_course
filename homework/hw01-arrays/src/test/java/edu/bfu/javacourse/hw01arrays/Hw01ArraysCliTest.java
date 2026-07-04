package edu.bfu.javacourse.hw01arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Hw01ArraysCliTest {
    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "task01|3,1,2|2,1,3",
            "task03|3,4,-2,8,0,5|4,8",
            "task08|2,3,4,5,17|4",
            "task09|1,2,3,4,5|1,0,3,0,5"
    })
    void runsSingleArrayCommands(String commandName, String input, String expectedOutput) {
        CliResult result = execute(commandName, input);

        assertEquals(0, result.exitCode());
        assertEquals(expectedOutput.replace("\n", System.lineSeparator()) + System.lineSeparator(), result.stdout());
        assertEquals("", result.stderr());
    }

    @Test
    void runsTheStatisticsCommand() {
        CliResult result = execute("task02", "2,3,4");

        assertEquals(0, result.exitCode());
        assertEquals(
                "sum=9" + System.lineSeparator()
                        + "product=24" + System.lineSeparator()
                        + "average=3.0" + System.lineSeparator(),
                result.stdout()
        );
        assertEquals("", result.stderr());
    }

    @Test
    void runsTheMultiplesCommand() {
        CliResult result = execute("task04", "3,5,6,10,15,7");

        assertEquals(0, result.exitCode());
        assertEquals(
                "multiplesOf3=3,6,15" + System.lineSeparator()
                        + "multiplesOf5=5,10,15" + System.lineSeparator(),
                result.stdout()
        );
        assertEquals("", result.stderr());
    }

    @Test
    void runsTheOccurrenceCountingCommand() {
        CliResult result = execute("task05", "4,4,1,4,1");

        assertEquals(0, result.exitCode());
        assertEquals(
                "4 -> 3" + System.lineSeparator()
                        + "1 -> 2" + System.lineSeparator(),
                result.stdout()
        );
        assertEquals("", result.stderr());
    }

    @Test
    void runsTheExtremaCommand() {
        CliResult result = execute("task06", "8,-4,15,0,3");

        assertEquals(0, result.exitCode());
        assertEquals(
                "min=-4" + System.lineSeparator()
                        + "max=15" + System.lineSeparator(),
                result.stdout()
        );
        assertEquals("", result.stderr());
    }

    @Test
    void runsThePairwiseSumCommand() {
        CliResult result = execute(
                "task07",
                "1,2,3,4,5,6,7,8,9,10",
                "10,9,8,7,6,5,4,3,2,1"
        );

        assertEquals(0, result.exitCode());
        assertEquals("11,11,11,11,11,11,11,11,11,11" + System.lineSeparator(), result.stdout());
        assertEquals("", result.stderr());
    }

    @Test
    void runsTheAdjacentPairSumCommand() {
        CliResult result = execute("task10", "1,2,3,4,5,6,7,8,9,10");

        assertEquals(0, result.exitCode());
        assertEquals("3,7,11,15,19" + System.lineSeparator(), result.stdout());
        assertEquals("", result.stderr());
    }

    @Test
    void printsUsageWhenNoSubcommandIsProvided() {
        CliResult result = execute();

        assertEquals(2, result.exitCode());
        assertTrue(result.stdout().contains("Usage: hw01-arrays"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpOnDemand() {
        CliResult result = execute("--help");

        assertEquals(0, result.exitCode());
        assertTrue(result.stdout().contains("task07"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpfulMessagesForParameterErrors() {
        CliResult invalidSubcommand = execute("missing");
        CliResult missingArgument = execute("task07", "1,2,3");

        assertEquals(2, invalidSubcommand.exitCode());
        assertTrue(invalidSubcommand.stderr().contains("Command error:"));
        assertTrue(invalidSubcommand.stderr().contains("Use '--help'"));

        assertEquals(2, missingArgument.exitCode());
        assertTrue(missingArgument.stderr().contains("Command error:"));
        assertTrue(missingArgument.stderr().contains("Missing required parameter"));
    }

    @Test
    void printsHelpfulMessagesForValidationErrors() {
        CliResult blankElement = execute("task01", "1,,2");
        CliResult wrongLength = execute("task07", "1,2,3", "4,5,6");
        CliResult invalidInteger = execute("task09", "1,two,3");
        CliResult invalidTask10Length = execute("task10", "1,2,3,4");

        assertEquals(2, blankElement.exitCode());
        assertEquals(
                "Invalid elements value '1,,2'. Element 2 is blank. Use comma-separated integers." + System.lineSeparator(),
                blankElement.stderr()
        );

        assertEquals(2, wrongLength.exitCode());
        assertEquals(
                "Invalid first array value '1,2,3'. Expected exactly 10 integers. Provide exactly 10 comma-separated integers."
                        + System.lineSeparator(),
                wrongLength.stderr()
        );

        assertEquals(2, invalidInteger.exitCode());
        assertEquals(
                "Invalid elements value '1,two,3'. Element 2 ('two') is not a valid integer. Use comma-separated integers."
                        + System.lineSeparator(),
                invalidInteger.stderr()
        );

        assertEquals(2, invalidTask10Length.exitCode());
        assertEquals(
                "Invalid elements value '1,2,3,4'. Expected exactly 10 integers. Provide exactly 10 comma-separated integers."
                        + System.lineSeparator(),
                invalidTask10Length.stderr()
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

        int exitCode = Hw01ArraysCli.execute(
                new String[]{"task01", "1,2,3"},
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
        int exitCode = Hw01ArraysCli.execute(
                args,
                new PrintWriter(stdout, true),
                new PrintWriter(stderr, true)
        );
        return new CliResult(exitCode, stdout.toString(), stderr.toString());
    }

    private record CliResult(int exitCode, String stdout, String stderr) {
    }
}
