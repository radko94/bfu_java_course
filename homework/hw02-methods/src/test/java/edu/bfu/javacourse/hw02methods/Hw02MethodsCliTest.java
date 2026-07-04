package edu.bfu.javacourse.hw02methods;

import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Hw02MethodsCliTest {
    @Test
    void runsCommandsWithArguments() {
        assertEquals("6" + System.lineSeparator(), execute("task01", "4", "3").stdout());
        assertEquals("5" + System.lineSeparator(), execute("task02", "0", "0", "3", "4").stdout());
        assertEquals(
                "Name:" + System.lineSeparator()
                        + "Ivan Ivanov" + System.lineSeparator()
                        + "Age:" + System.lineSeparator()
                        + "34" + System.lineSeparator()
                        + "Position:" + System.lineSeparator()
                        + "Manager" + System.lineSeparator(),
                execute("task03", "Ivan", "Ivanov", "34", "Manager").stdout()
        );
        assertEquals("660" + System.lineSeparator(), execute("task04", "5", "2", "80").stdout());
        assertEquals("28" + System.lineSeparator(), execute("task05", "8.5", "2", "2", "3").stdout());
        assertEquals("x^2 - 7x + 12 = 0" + System.lineSeparator(), execute("task06", "3", "4").stdout());
        assertEquals("true" + System.lineSeparator(), execute("task07", "3", "4", "5").stdout());
        assertEquals(
                "true" + System.lineSeparator(),
                execute(
                        "task08",
                        "--arr1",
                        "1,2,3,4,5,6,7,8,9,10",
                        "--arr2",
                        "10,9,8,7,6,5,4,3,2,1"
                ).stdout()
        );
        assertEquals("17" + System.lineSeparator(), execute("task10", "7").stdout());
    }

    @Test
    void printsUsageWhenNoSubcommandIsProvided() {
        CliResult result = execute();

        assertEquals(2, result.exitCode());
        assertTrue(result.stdout().contains("Usage: hw02-methods"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpOnDemand() {
        CliResult result = execute("--help");

        assertEquals(0, result.exitCode());
        assertTrue(result.stdout().contains("task10"));
        assertTrue(result.stdout().contains("task01"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpfulMessagesForParameterErrors() {
        CliResult invalidSubcommandResult = execute("missing");
        CliResult missingArgumentResult = execute("task02", "1", "2", "3");

        assertEquals(2, invalidSubcommandResult.exitCode());
        assertTrue(invalidSubcommandResult.stderr().contains("Command error:"));
        assertTrue(invalidSubcommandResult.stderr().contains("Use '--help'"));

        assertEquals(2, missingArgumentResult.exitCode());
        assertTrue(missingArgumentResult.stderr().contains("Command error:"));
        assertTrue(missingArgumentResult.stderr().contains("Missing required parameter"));
    }

    @Test
    void printsHelpfulMessagesForValidationErrors() {
        CliResult negativeTriangleInput = execute("task01", "-4", "3");
        CliResult invalidCoordinate = execute("task02", "abc", "0", "1", "2");
        CliResult invalidAge = execute("task03", "Ivan", "Ivanov", "-1", "Manager");
        CliResult invalidTicket = execute("task04", "5", "2", "-1");
        CliResult invalidOrder = execute("task05", "8.5", "2", "2", "-1");
        CliResult invalidArray = execute("task08", "--arr1", "1,2,3", "--arr2", "1,2,3,4,5,6,7,8,9,10");
        CliResult invalidIndex = execute("task10", "0");

        assertEquals(0, negativeTriangleInput.exitCode());
        assertEquals("-1" + System.lineSeparator(), negativeTriangleInput.stdout());

        assertEquals(2, invalidCoordinate.exitCode());
        assertEquals("Invalid x1 value 'abc'. Expected a decimal number." + System.lineSeparator(), invalidCoordinate.stderr());

        assertEquals(2, invalidAge.exitCode());
        assertEquals(
                "Invalid age value '-1'. Expected a non-negative integer." + System.lineSeparator(),
                invalidAge.stderr()
        );

        assertEquals(2, invalidTicket.exitCode());
        assertEquals(
                "Invalid ticket value '-1'. Expected a non-negative decimal number." + System.lineSeparator(),
                invalidTicket.stderr()
        );

        assertEquals(2, invalidOrder.exitCode());
        assertEquals(
                "Invalid drinks_amount value '-1'. Expected a non-negative integer." + System.lineSeparator(),
                invalidOrder.stderr()
        );

        assertEquals(2, invalidArray.exitCode());
        assertEquals(
                "Invalid arr1 value '1,2,3'. Expected exactly 10 comma-separated numbers." + System.lineSeparator(),
                invalidArray.stderr()
        );

        assertEquals(2, invalidIndex.exitCode());
        assertEquals("Invalid n value '0'. Expected a positive integer." + System.lineSeparator(), invalidIndex.stderr());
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

        int exitCode = Hw02MethodsCli.execute(
                new String[]{"task10", "4"},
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
        int exitCode = Hw02MethodsCli.execute(
                args,
                new PrintWriter(stdout, true),
                new PrintWriter(stderr, true)
        );
        return new CliResult(exitCode, stdout.toString(), stderr.toString());
    }

    private record CliResult(int exitCode, String stdout, String stderr) {
    }
}
