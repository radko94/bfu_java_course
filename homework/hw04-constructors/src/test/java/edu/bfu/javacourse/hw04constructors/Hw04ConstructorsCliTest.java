package edu.bfu.javacourse.hw04constructors;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.PrintWriter;
import java.io.StringWriter;
import org.junit.jupiter.api.Test;

class Hw04ConstructorsCliTest {
    @Test
    void noArgumentsPrintsUsageToStdout() {
        ExecutionResult result = execute();

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertTrue(result.stdout().contains("Usage: hw04-constructors")),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void helpOptionPrintsUsageToStdout() {
        ExecutionResult result = execute("--help");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertTrue(result.stdout().contains("Usage: hw04-constructors")),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task02PrintsDistance() {
        ExecutionResult result = execute("task02", "0", "0", "3", "4");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals("5.0\n", result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task01PrintsSumAndDifference() {
        ExecutionResult result = execute("task01", "1", "2", "1", "3");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals("sum=5/6\ndifference=1/6\n", result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task03PrintsFourStudents() {
        ExecutionResult result = execute(
                "task03",
                "Ana", "Ivanova", "5.5", "FEMALE",
                "Boris", "Petrov", "4.0", "MALE",
                "Chris", "Dimitrov", "6.0", "OTHER",
                "Dani", "Georgieva", "5.0", "FEMALE");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals(
                        """
                        Student[firstName=Ana, lastName=Ivanova, grade=5.5, gender=FEMALE]
                        Student[firstName=Boris, lastName=Petrov, grade=4.0, gender=MALE]
                        Student[firstName=Chris, lastName=Dimitrov, grade=6.0, gender=OTHER]
                        Student[firstName=Dani, lastName=Georgieva, grade=5.0, gender=FEMALE]
                        """,
                        result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task04PrintsTriangleMeasurements() {
        ExecutionResult result = execute("task04", "3", "4", "5");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals(
                        "Triangle[a=3.0, b=4.0, c=5.0, perimeter=12.0, area=6.0]\n",
                        result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task05PrintsFormattedTime() {
        ExecutionResult result = execute("task05", "9", "5", "7", "45");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals("09:05:07.045\n", result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task06PrintsFormattedDate() {
        ExecutionResult result = execute("task06", "29", "2", "4", "2024");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals("29.02.2024 (Thursday)\n", result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task07PrintsReceipt() {
        ExecutionResult result = execute("task07", "15", "3", "2024", "12.50", "2.50");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals("Receipt[date=15.03.2024, amount=12.5, tax=2.5]\n", result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task08PrintsAllComparisonOutcomes() {
        ExecutionResult firstBetter = execute("task08", "32", "2.1", "CPU1", "GPU1", "16", "4.5", "CPU2", "GPU2");
        ExecutionResult secondBetter = execute("task08", "8", "4.1", "CPU1", "GPU1", "16", "2.5", "CPU2", "GPU2");
        ExecutionResult equivalent = execute("task08", "16", "3.2", "CPU1", "GPU1", "16", "3.2", "CPU2", "GPU2");

        assertAll(
                () -> assertEquals("Laptop 1 is better.\n", firstBetter.stdout()),
                () -> assertEquals("Laptop 2 is better.\n", secondBetter.stdout()),
                () -> assertEquals("The laptops are equivalent.\n", equivalent.stdout()),
                () -> assertEquals(0, firstBetter.exitCode()),
                () -> assertEquals(0, secondBetter.exitCode()),
                () -> assertEquals(0, equivalent.exitCode()));
    }

    @Test
    void task09PrintsDeliveryFields() {
        ExecutionResult result = execute("task09", "2.5", "14.99", "true");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals("Delivery[packageWeight=2.5, packagePrice=14.99, isUrgent=true]\n", result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task10PrintsShipFields() {
        ExecutionResult result = execute("task10", "Cargo", "25000", "180.5", "Containers", "Oceanic");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals(
                        "Ship[type=Cargo, weight=25000.0, length=180.5, cargoType=Containers, companyName=Oceanic]\n",
                        result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void task11PrintsUserFields() {
        ExecutionResult result = execute("task11", "alex", "secret", "2026-07-02", "male");

        assertAll(
                () -> assertEquals(0, result.exitCode()),
                () -> assertEquals(
                        "User[userName=alex, password=secret, registrationDate=2026-07-02, gender=MALE]\n",
                        result.stdout()),
                () -> assertEquals("", result.stderr()));
    }

    @Test
    void validationAndUsageErrorsGoToStderrWithExitCodeTwo() {
        ExecutionResult validationError = execute("task06", "31", "2", "1", "2024");
        ExecutionResult parseError = execute("task02", "abc", "0", "3", "4");
        ExecutionResult usageError = execute("task10", "Cargo", "1");
        ExecutionResult booleanError = execute("task09", "2.5", "14.99", "maybe");
        ExecutionResult genderError = execute("task11", "alex", "secret", "2026-07-02", "robot");

        assertAll(
                () -> assertEquals(2, validationError.exitCode()),
                () -> assertEquals("", validationError.stdout()),
                () -> assertTrue(validationError.stderr().contains("Invalid date values")),
                () -> assertEquals(2, parseError.exitCode()),
                () -> assertEquals("", parseError.stdout()),
                () -> assertEquals("Invalid x1 value 'abc'. Expected a decimal number.\n", parseError.stderr()),
                () -> assertEquals(2, usageError.exitCode()),
                () -> assertEquals("", usageError.stdout()),
                () -> assertTrue(usageError.stderr().contains("Missing required parameters")),
                () -> assertTrue(usageError.stderr().contains("Use --help for usage.")),
                () -> assertEquals(
                        "Invalid isUrgent value 'maybe'. Expected true or false.\n",
                        booleanError.stderr()),
                () -> assertEquals(
                        "Invalid gender value 'robot'. Expected one of: MALE, FEMALE, OTHER.\n",
                        genderError.stderr()));
    }

    private static ExecutionResult execute(String... args) {
        StringWriter stdout = new StringWriter();
        StringWriter stderr = new StringWriter();
        int exitCode = Hw04ConstructorsCli.execute(
                args,
                new PrintWriter(stdout, true),
                new PrintWriter(stderr, true));
        return new ExecutionResult(exitCode, stdout.toString(), stderr.toString());
    }

    private record ExecutionResult(int exitCode, String stdout, String stderr) {
    }
}
