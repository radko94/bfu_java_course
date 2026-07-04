package edu.bfu.javacourse.hw00basics;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Spec;

import java.io.PrintWriter;
import java.util.concurrent.Callable;

@Command(
        name = "hw00-basics",
        mixinStandardHelpOptions = true,
        version = "hw00-basics 0.1.0-SNAPSHOT",
        description = "BFU Java course homework 00: expressions, conditions, loops, and console output.",
        subcommands = {
                Hw00BasicsCli.Task01Command.class,
                Hw00BasicsCli.Task02Command.class,
                Hw00BasicsCli.Task03Command.class,
                Hw00BasicsCli.Task04Command.class,
                Hw00BasicsCli.Task05Command.class,
                Hw00BasicsCli.Task06Command.class,
                Hw00BasicsCli.Task07Command.class,
                Hw00BasicsCli.Task08Command.class,
                Hw00BasicsCli.Task09Command.class,
                Hw00BasicsCli.Task10Command.class,
                Hw00BasicsCli.Task11Command.class,
                Hw00BasicsCli.Task12Command.class,
                Hw00BasicsCli.Task13Command.class,
                Hw00BasicsCli.Task14Command.class,
                Hw00BasicsCli.Task15Command.class,
                Hw00BasicsCli.Task16Command.class
        }
)
public final class Hw00BasicsCli implements Callable<Integer> {
    @Spec
    private CommandSpec spec;

    public static int execute(String[] args, PrintWriter out, PrintWriter err) {
        CommandLine commandLine = new CommandLine(new Hw00BasicsCli());
        commandLine.setOut(out);
        commandLine.setErr(err);
        commandLine.setParameterExceptionHandler(Hw00BasicsCli::handleParameterException);
        commandLine.setExecutionExceptionHandler(Hw00BasicsCli::handleExecutionException);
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

    @Command(name = "task01", description = "Print the value of the first arithmetic expression.")
    public static final class Task01Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLine(OutputFormats.formatDouble(ExpressionTasks.task01()));
            return 0;
        }
    }

    @Command(name = "task02", description = "Print the value of the second arithmetic expression.")
    public static final class Task02Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLine(OutputFormats.formatDouble(ExpressionTasks.task02()));
            return 0;
        }
    }

    @Command(name = "task03", description = "Print the value of the third arithmetic expression.")
    public static final class Task03Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLine(OutputFormats.formatDouble(ExpressionTasks.task03()));
            return 0;
        }
    }

    @Command(name = "task04", description = "Print the value of the fourth arithmetic expression.")
    public static final class Task04Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLine(OutputFormats.formatDouble(ExpressionTasks.task04()));
            return 0;
        }
    }

    @Command(name = "task05", description = "Print the value of the inverse-power arithmetic expression.")
    public static final class Task05Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLine(OutputFormats.formatDouble(ExpressionTasks.task05()));
            return 0;
        }
    }

    @Command(name = "task06", description = "Evaluate whether the squared sums are equal.")
    public static final class Task06Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLine(OutputFormats.formatBoolean(ExpressionTasks.task06()));
            return 0;
        }
    }

    @Command(name = "task07", description = "Evaluate the modulo equality expression.")
    public static final class Task07Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLine(OutputFormats.formatBoolean(ExpressionTasks.task07()));
            return 0;
        }
    }

    @Command(name = "task08", description = "Evaluate the negated boolean conjunction.")
    public static final class Task08Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLine(OutputFormats.formatBoolean(ExpressionTasks.task08()));
            return 0;
        }
    }

    @Command(name = "task09", description = "Evaluate the boolean expression with two negations.")
    public static final class Task09Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLine(OutputFormats.formatBoolean(ExpressionTasks.task09()));
            return 0;
        }
    }

    @Command(name = "task10", description = "Print the number of days in a month.")
    public static final class Task10Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "MONTH", description = "Month number from 1 to 12.")
        private String monthText;

        @Override
        public Integer call() {
            int month = CliNumberParser.parseMonth(monthText);
            printLine(Integer.toString(MonthDaysCalculator.daysInMonth(month)));
            return 0;
        }
    }

    @Command(name = "task11", description = "Compute the sum of the task 11 series up to n.")
    public static final class Task11Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "N", description = "Positive integer upper bound.")
        private String nText;

        @Override
        public Integer call() {
            int n = CliNumberParser.parsePositiveInteger("n", nText);
            printLine(OutputFormats.formatDouble(SeriesTasks.sumTask11(n)));
            return 0;
        }
    }

    @Command(name = "task12", description = "Compute the product of the task 12 series up to n.")
    public static final class Task12Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "N", description = "Positive integer upper bound.")
        private String nText;

        @Override
        public Integer call() {
            int n = CliNumberParser.parsePositiveInteger("n", nText);
            printLine(OutputFormats.formatDouble(SeriesTasks.productTask12(n)));
            return 0;
        }
    }

    @Command(name = "task13", description = "Count numbers divisible by 7 from -1 to a negative integer.")
    public static final class Task13Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "END", description = "Negative integer interval end.")
        private String endText;

        @Override
        public Integer call() {
            int end = CliNumberParser.parseNegativeInteger("end", endText);
            printLine(Integer.toString(DivisibleBySevenCounter.countFromMinusOneTo(end)));
            return 0;
        }
    }

    @Command(name = "task14", description = "Print positive integers whose square is smaller than the given limit.")
    public static final class Task14Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "LIMIT", description = "Positive integer limit.")
        private String limitText;

        @Override
        public Integer call() {
            int limit = CliNumberParser.parsePositiveInteger("limit", limitText);
            printLine(OutputFormats.formatIntegerList(SquareSequenceTask.positiveIntegersWithSquareLessThan(limit)));
            return 0;
        }
    }

    @Command(name = "task15", description = "Print positive numbers whose sum with their successor is at most the given limit.")
    public static final class Task15Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "LIMIT", description = "Positive integer limit.")
        private String limitText;

        @Override
        public Integer call() {
            int limit = CliNumberParser.parsePositiveInteger("limit", limitText);
            printLine(OutputFormats.formatIntegerList(ConsecutiveNumbersTask.numbersInConsecutivePairsWhoseSumAtMost(limit)));
            return 0;
        }
    }

    @Command(name = "task16", description = "Draw a hollow triangle with the given number of rows.")
    public static final class Task16Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ROWS", description = "Positive integer row count.")
        private String rowsText;

        @Option(
                names = {"-s", "--symbol"},
                defaultValue = "o",
                description = "Single non-whitespace character used to draw the triangle."
        )
        private String symbolText;

        @Override
        public Integer call() {
            int rows = CliNumberParser.parsePositiveInteger("rows", rowsText);
            char symbol = CliNumberParser.parseSymbol(symbolText);
            printLine(HollowTrianglePrinter.render(rows, symbol));
            return 0;
        }
    }
}
