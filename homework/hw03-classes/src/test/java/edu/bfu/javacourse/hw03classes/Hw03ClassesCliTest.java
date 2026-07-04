package edu.bfu.javacourse.hw03classes;

import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Hw03ClassesCliTest {
    @Test
    void runsAllImplementedTaskCommands() {
        assertCliResult(
                execute("task01", "1", "3", "2", "5"),
                0,
                "sum=11/15" + System.lineSeparator() + "difference=-1/15" + System.lineSeparator(),
                ""
        );
        assertCliResult(
                execute("task02", "0", "0", "3", "4"),
                0,
                "distance=5" + System.lineSeparator(),
                ""
        );
        assertCliResult(
                execute(
                        "task03",
                        "Ivan", "Ivanov", "5.50", "male",
                        "Maria", "Petrova", "6", "female",
                        "Georgi", "Dimitrov", "4.25", "male",
                        "Elena", "Stoyanova", "5", "female"
                ),
                0,
                "Student[firstName=Ivan, lastName=Ivanov, grade=5.5, gender=male]" + System.lineSeparator()
                        + "Student[firstName=Maria, lastName=Petrova, grade=6, gender=female]" + System.lineSeparator()
                        + "Student[firstName=Georgi, lastName=Dimitrov, grade=4.25, gender=male]" + System.lineSeparator()
                        + "Student[firstName=Elena, lastName=Stoyanova, grade=5, gender=female]" + System.lineSeparator(),
                ""
        );
        assertCliResult(
                execute("task04", "3", "4", "5"),
                0,
                "Triangle[a=3, b=4, c=5, alpha=36.86989764584401, beta=53.13010235415599, gamma=90]"
                        + System.lineSeparator(),
                ""
        );
        assertCliResult(
                execute("task05", "9", "7", "5", "3"),
                0,
                "09:07:05.003" + System.lineSeparator(),
                ""
        );
        assertCliResult(
                execute(
                        "task06",
                        "1", "1", "1", "2025",
                        "2", "1", "2", "2025",
                        "3", "1", "3", "2025",
                        "4", "1", "4", "2025",
                        "5", "1", "5", "2025"
                ),
                0,
                "2025-01-01 (dayOfWeek=1)" + System.lineSeparator()
                        + "2025-01-02 (dayOfWeek=2)" + System.lineSeparator()
                        + "2025-01-03 (dayOfWeek=3)" + System.lineSeparator()
                        + "2025-01-04 (dayOfWeek=4)" + System.lineSeparator()
                        + "2025-01-05 (dayOfWeek=5)" + System.lineSeparator(),
                ""
        );
        assertCliResult(
                execute("task07", "29", "2", "4", "2024", "123.45", "24.69"),
                0,
                "Receipt[date=2024-02-29 (dayOfWeek=4), amount=123.45, tax=24.69]" + System.lineSeparator(),
                ""
        );
        assertCliResult(
                execute("task08", "16", "2.8", "Ryzen7", "RTX4060", "8", "3.6", "CoreI7", "RTX4050"),
                0,
                "Laptop[ram=16GB, cpuClock=2.8GHz, cpuModel=Ryzen7, gpuModel=RTX4060]" + System.lineSeparator()
                        + "Laptop[ram=8GB, cpuClock=3.6GHz, cpuModel=CoreI7, gpuModel=RTX4050]" + System.lineSeparator()
                        + "better=first" + System.lineSeparator(),
                ""
        );
        assertCliResult(
                execute("task08", "8", "2.8", "Ryzen5", "RTX3050", "16", "2.0", "Ryzen7", "RTX4060"),
                0,
                "Laptop[ram=8GB, cpuClock=2.8GHz, cpuModel=Ryzen5, gpuModel=RTX3050]" + System.lineSeparator()
                        + "Laptop[ram=16GB, cpuClock=2GHz, cpuModel=Ryzen7, gpuModel=RTX4060]" + System.lineSeparator()
                        + "better=second" + System.lineSeparator(),
                ""
        );
        assertCliResult(
                execute("task08", "16", "2.8", "Ryzen7", "RTX4060", "16", "2.8", "Ryzen7", "RTX4060"),
                0,
                "Laptop[ram=16GB, cpuClock=2.8GHz, cpuModel=Ryzen7, gpuModel=RTX4060]" + System.lineSeparator()
                        + "Laptop[ram=16GB, cpuClock=2.8GHz, cpuModel=Ryzen7, gpuModel=RTX4060]" + System.lineSeparator()
                        + "better=equal" + System.lineSeparator(),
                ""
        );
    }

    @Test
    void printsUsageWhenNoSubcommandIsProvided() {
        CliResult result = execute();

        assertEquals(2, result.exitCode());
        assertTrue(result.stdout().contains("Usage: hw03-classes"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpOnDemand() {
        CliResult result = execute("--help");

        assertEquals(0, result.exitCode());
        assertTrue(result.stdout().contains("task08"));
        assertEquals("", result.stderr());
    }

    @Test
    void printsHelpfulMessagesForParameterErrors() {
        CliResult invalidCommand = execute("missing");
        CliResult missingArgument = execute("task05", "1", "2");

        assertEquals(2, invalidCommand.exitCode());
        assertTrue(invalidCommand.stderr().contains("Command error:"));
        assertTrue(invalidCommand.stderr().contains("Use '--help'"));

        assertEquals(2, missingArgument.exitCode());
        assertTrue(missingArgument.stderr().contains("Missing required parameters"));
    }

    @Test
    void printsHelpfulMessagesForValidationErrors() {
        CliResult invalidRational = execute("task01", "1", "0", "2", "3");
        CliResult invalidPoint = execute("task02", "1", "bad", "2", "3");
        CliResult invalidStudent = execute(
                "task03",
                "Ivan", "Ivanov", "5", "male",
                "Maria", "Petrova", "oops", "female",
                "Georgi", "Dimitrov", "4", "male",
                "Elena", "Stoyanova", "5", "female"
        );
        CliResult invalidTriangle = execute("task04", "1", "2", "3");
        CliResult invalidTime = execute("task05", "24", "0", "0", "0");
        CliResult invalidDates = execute(
                "task06",
                "1", "1", "1", "2025",
                "2", "1", "2", "2025",
                "31", "2", "3", "2025",
                "4", "1", "4", "2025",
                "5", "1", "5", "2025"
        );
        CliResult invalidReceipt = execute("task07", "31", "2", "3", "2025", "12", "-1");
        CliResult invalidLaptop = execute("task08", "16", "0", "CPU", "GPU", "8", "3", "CPU2", "GPU2");

        assertEquals(
                "Invalid denominator value '0'. Expected a non-zero integer." + System.lineSeparator(),
                invalidRational.stderr()
        );
        assertEquals(
                "Invalid y1 value 'bad'. Expected a decimal number." + System.lineSeparator(),
                invalidPoint.stderr()
        );
        assertEquals(
                "Invalid grade value 'oops'. Expected a decimal number." + System.lineSeparator(),
                invalidStudent.stderr()
        );
        assertEquals(
                "Invalid triangle sides '1, 2, 3'. Expected three positive lengths that satisfy the triangle inequality."
                        + System.lineSeparator(),
                invalidTriangle.stderr()
        );
        assertEquals(
                "Invalid hour value '24'. Expected an integer from 0 to 23." + System.lineSeparator(),
                invalidTime.stderr()
        );
        assertEquals(
                "Invalid dayOfMonth value '31'. Expected a valid calendar day for month 2 and year 2025."
                        + System.lineSeparator(),
                invalidDates.stderr()
        );
        assertEquals(
                "Invalid dayOfMonth value '31'. Expected a valid calendar day for month 2 and year 2025."
                        + System.lineSeparator(),
                invalidReceipt.stderr()
        );
        assertEquals(
                "Invalid cpuClock value '0'. Expected a decimal number greater than 0." + System.lineSeparator(),
                invalidLaptop.stderr()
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

        int exitCode = Hw03ClassesCli.execute(
                new String[]{"task05", "1", "2", "3", "4"},
                brokenStdout,
                new PrintWriter(stderr, true)
        );

        assertEquals(1, exitCode);
        assertEquals(
                "Unexpected runtime error: synthetic failure" + System.lineSeparator(),
                stderr.toString()
        );
    }

    private static void assertCliResult(CliResult result, int expectedExitCode, String expectedStdout, String expectedStderr) {
        assertEquals(expectedExitCode, result.exitCode());
        assertEquals(expectedStdout, result.stdout());
        assertEquals(expectedStderr, result.stderr());
    }

    private static CliResult execute(String... args) {
        StringWriter stdout = new StringWriter();
        StringWriter stderr = new StringWriter();
        int exitCode = Hw03ClassesCli.execute(
                args,
                new PrintWriter(stdout, true),
                new PrintWriter(stderr, true)
        );
        return new CliResult(exitCode, stdout.toString(), stderr.toString());
    }

    private record CliResult(int exitCode, String stdout, String stderr) {
    }
}
