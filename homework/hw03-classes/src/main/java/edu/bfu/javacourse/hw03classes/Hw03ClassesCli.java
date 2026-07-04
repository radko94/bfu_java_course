package edu.bfu.javacourse.hw03classes;

import edu.bfu.javacourse.hw03classes.task01.Rational;
import edu.bfu.javacourse.hw03classes.task02.CoordinatePoint;
import edu.bfu.javacourse.hw03classes.task03.Student;
import edu.bfu.javacourse.hw03classes.task03.StudentRoster;
import edu.bfu.javacourse.hw03classes.task04.Triangle;
import edu.bfu.javacourse.hw03classes.task05.HomeworkTime;
import edu.bfu.javacourse.hw03classes.task06.HomeworkDateBatch;
import edu.bfu.javacourse.hw03classes.task07.HomeworkDate;
import edu.bfu.javacourse.hw03classes.task07.Receipt;
import edu.bfu.javacourse.hw03classes.task08.Laptop;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Spec;

import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.Callable;

@Command(
        name = "hw03-classes",
        mixinStandardHelpOptions = true,
        version = "hw03-classes 0.1.0-SNAPSHOT",
        description = "BFU Java course homework 03: classes.",
        subcommands = {
                Hw03ClassesCli.Task01Command.class,
                Hw03ClassesCli.Task02Command.class,
                Hw03ClassesCli.Task03Command.class,
                Hw03ClassesCli.Task04Command.class,
                Hw03ClassesCli.Task05Command.class,
                Hw03ClassesCli.Task06Command.class,
                Hw03ClassesCli.Task07Command.class,
                Hw03ClassesCli.Task08Command.class
        }
)
public final class Hw03ClassesCli implements Callable<Integer> {
    @Spec
    private CommandSpec spec;

    public static int execute(String[] args, PrintWriter out, PrintWriter err) {
        CommandLine commandLine = new CommandLine(new Hw03ClassesCli());
        commandLine.setOut(out);
        commandLine.setErr(err);
        commandLine.setParameterExceptionHandler(Hw03ClassesCli::handleParameterException);
        commandLine.setExecutionExceptionHandler(Hw03ClassesCli::handleExecutionException);
        return commandLine.execute(args);
    }

    @Override
    public Integer call() {
        spec.commandLine().usage(spec.commandLine().getOut());
        return 2;
    }

    private static int handleParameterException(ParameterException exception, String[] args) {
        CommandLine commandLine = exception.getCommandLine();
        PrintWriter err = commandLine.getErr();
        err.println("Command error: " + exception.getMessage());
        err.println("Use '--help' to inspect the available commands and parameters.");
        commandLine.usage(err);
        err.flush();
        return 2;
    }

    private static int handleExecutionException(Exception exception, CommandLine commandLine, CommandLine.ParseResult parseResult) {
        PrintWriter err = commandLine.getErr();
        if (exception instanceof ValidationException validationException) {
            err.println(validationException.getMessage());
            err.flush();
            return 2;
        }

        err.println("Unexpected runtime error: " + exception.getMessage());
        err.flush();
        return 1;
    }

    abstract static class AbstractTaskCommand implements Callable<Integer> {
        @Spec
        protected CommandSpec spec;

        protected void printLine(String value) {
            spec.commandLine().getOut().println(value);
        }
    }

    @Command(name = "task01", description = "Add and subtract two rational numbers.")
    public static final class Task01Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "NUMERATOR1", description = "Numerator of the first rational number.")
        private String numerator1Text;

        @Parameters(index = "1", paramLabel = "DENOMINATOR1", description = "Denominator of the first rational number.")
        private String denominator1Text;

        @Parameters(index = "2", paramLabel = "NUMERATOR2", description = "Numerator of the second rational number.")
        private String numerator2Text;

        @Parameters(index = "3", paramLabel = "DENOMINATOR2", description = "Denominator of the second rational number.")
        private String denominator2Text;

        @Override
        public Integer call() {
            Rational first = new Rational(
                    CliParsers.parseInteger("numerator1", numerator1Text),
                    CliParsers.parseInteger("denominator1", denominator1Text)
            );
            Rational second = new Rational(
                    CliParsers.parseInteger("numerator2", numerator2Text),
                    CliParsers.parseInteger("denominator2", denominator2Text)
            );
            printLine("sum=" + first.add(second));
            printLine("difference=" + first.subtract(second));
            return 0;
        }
    }

    @Command(name = "task02", description = "Create two points and print their Euclidean distance.")
    public static final class Task02Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "X1", description = "X coordinate of the first point.")
        private String x1Text;

        @Parameters(index = "1", paramLabel = "Y1", description = "Y coordinate of the first point.")
        private String y1Text;

        @Parameters(index = "2", paramLabel = "X2", description = "X coordinate of the second point.")
        private String x2Text;

        @Parameters(index = "3", paramLabel = "Y2", description = "Y coordinate of the second point.")
        private String y2Text;

        @Override
        public Integer call() {
            CoordinatePoint first = new CoordinatePoint(
                    CliParsers.parseBigDecimal("x1", x1Text).doubleValue(),
                    CliParsers.parseBigDecimal("y1", y1Text).doubleValue()
            );
            CoordinatePoint second = new CoordinatePoint(
                    CliParsers.parseBigDecimal("x2", x2Text).doubleValue(),
                    CliParsers.parseBigDecimal("y2", y2Text).doubleValue()
            );
            printLine("distance=" + OutputFormats.formatDouble(first.distanceTo(second)));
            return 0;
        }
    }

    @Command(name = "task03", description = "Store and print four students.")
    public static final class Task03Command extends AbstractTaskCommand {
        @Parameters(
                arity = "16",
                paramLabel = "STUDENT_DATA",
                description = "Four groups of: firstName lastName grade gender."
        )
        private List<String> values;

        @Override
        public Integer call() {
            StudentRoster roster = new StudentRoster(List.of(
                    studentAt(0),
                    studentAt(4),
                    studentAt(8),
                    studentAt(12)
            ));
            printLine(roster.formatForPrint());
            return 0;
        }

        private Student studentAt(int offset) {
            return new Student(
                    values.get(offset),
                    values.get(offset + 1),
                    CliParsers.parseBigDecimal("grade", values.get(offset + 2)),
                    values.get(offset + 3)
            );
        }
    }

    @Command(name = "task04", description = "Store and print a triangle when three sides are valid.")
    public static final class Task04Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "A", description = "First triangle side.")
        private String aText;

        @Parameters(index = "1", paramLabel = "B", description = "Second triangle side.")
        private String bText;

        @Parameters(index = "2", paramLabel = "C", description = "Third triangle side.")
        private String cText;

        @Override
        public Integer call() {
            Triangle triangle = Triangle.fromSides(
                    CliParsers.parseBigDecimal("a", aText).doubleValue(),
                    CliParsers.parseBigDecimal("b", bText).doubleValue(),
                    CliParsers.parseBigDecimal("c", cText).doubleValue()
            );
            printLine(triangle.formatForPrint());
            return 0;
        }
    }

    @Command(name = "task05", description = "Store and print a validated time value.")
    public static final class Task05Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "HOUR", description = "Hour from 0 to 23.")
        private String hourText;

        @Parameters(index = "1", paramLabel = "MINUTE", description = "Minute from 0 to 59.")
        private String minuteText;

        @Parameters(index = "2", paramLabel = "SECOND", description = "Second from 0 to 59.")
        private String secondText;

        @Parameters(index = "3", paramLabel = "MILLISECOND", description = "Millisecond from 0 to 999.")
        private String millisecondText;

        @Override
        public Integer call() {
            HomeworkTime time = new HomeworkTime(
                    CliParsers.parseInteger("hour", hourText),
                    CliParsers.parseInteger("minute", minuteText),
                    CliParsers.parseInteger("second", secondText),
                    CliParsers.parseInteger("millisecond", millisecondText)
            );
            printLine(time.formatForPrint());
            return 0;
        }
    }

    @Command(name = "task06", description = "Store and print five validated dates.")
    public static final class Task06Command extends AbstractTaskCommand {
        @Parameters(
                arity = "20",
                paramLabel = "DATE_DATA",
                description = "Five groups of: dayOfMonth month dayOfWeek year."
        )
        private List<String> values;

        @Override
        public Integer call() {
            HomeworkDateBatch batch = new HomeworkDateBatch(List.of(
                    dateAt(0),
                    dateAt(4),
                    dateAt(8),
                    dateAt(12),
                    dateAt(16)
            ));
            printLine(batch.formatForPrint());
            return 0;
        }

        private HomeworkDate dateAt(int offset) {
            return new HomeworkDate(
                    CliParsers.parseInteger("dayOfMonth", values.get(offset)),
                    CliParsers.parseInteger("month", values.get(offset + 1)),
                    CliParsers.parseInteger("dayOfWeek", values.get(offset + 2)),
                    CliParsers.parseInteger("year", values.get(offset + 3))
            );
        }
    }

    @Command(name = "task07", description = "Store and print a validated receipt with a composed date.")
    public static final class Task07Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "DAY_OF_MONTH", description = "Calendar day of month.")
        private String dayOfMonthText;

        @Parameters(index = "1", paramLabel = "MONTH", description = "Month from 1 to 12.")
        private String monthText;

        @Parameters(index = "2", paramLabel = "DAY_OF_WEEK", description = "Day of week from 1 to 7.")
        private String dayOfWeekText;

        @Parameters(index = "3", paramLabel = "YEAR", description = "Positive year value.")
        private String yearText;

        @Parameters(index = "4", paramLabel = "AMOUNT", description = "Receipt amount.")
        private String amountText;

        @Parameters(index = "5", paramLabel = "TAX", description = "Receipt tax.")
        private String taxText;

        @Override
        public Integer call() {
            HomeworkDate date = new HomeworkDate(
                    CliParsers.parseInteger("dayOfMonth", dayOfMonthText),
                    CliParsers.parseInteger("month", monthText),
                    CliParsers.parseInteger("dayOfWeek", dayOfWeekText),
                    CliParsers.parseInteger("year", yearText)
            );
            Receipt receipt = new Receipt(
                    date,
                    CliParsers.parseBigDecimal("amount", amountText),
                    CliParsers.parseBigDecimal("tax", taxText)
            );
            printLine(receipt.formatForPrint());
            return 0;
        }
    }

    @Command(name = "task08", description = "Compare two laptops with RAM as the primary criterion.")
    public static final class Task08Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "RAM1", description = "RAM of the first laptop in GB.")
        private String ram1Text;

        @Parameters(index = "1", paramLabel = "CLOCK1", description = "CPU clock of the first laptop in GHz.")
        private String clock1Text;

        @Parameters(index = "2", paramLabel = "CPU1", description = "CPU model of the first laptop.")
        private String cpu1Text;

        @Parameters(index = "3", paramLabel = "GPU1", description = "GPU model of the first laptop.")
        private String gpu1Text;

        @Parameters(index = "4", paramLabel = "RAM2", description = "RAM of the second laptop in GB.")
        private String ram2Text;

        @Parameters(index = "5", paramLabel = "CLOCK2", description = "CPU clock of the second laptop in GHz.")
        private String clock2Text;

        @Parameters(index = "6", paramLabel = "CPU2", description = "CPU model of the second laptop.")
        private String cpu2Text;

        @Parameters(index = "7", paramLabel = "GPU2", description = "GPU model of the second laptop.")
        private String gpu2Text;

        @Override
        public Integer call() {
            Laptop first = new Laptop(
                    CliParsers.parsePositiveInteger("ram", ram1Text),
                    CliParsers.parseBigDecimal("cpuClock", clock1Text).doubleValue(),
                    cpu1Text,
                    gpu1Text
            );
            Laptop second = new Laptop(
                    CliParsers.parsePositiveInteger("ram", ram2Text),
                    CliParsers.parseBigDecimal("cpuClock", clock2Text).doubleValue(),
                    cpu2Text,
                    gpu2Text
            );

            printLine(first.formatForPrint());
            printLine(second.formatForPrint());

            int comparison = first.compareTo(second);
            if (comparison > 0) {
                printLine("better=first");
            } else if (comparison < 0) {
                printLine("better=second");
            } else {
                printLine("better=equal");
            }
            return 0;
        }
    }
}
