package edu.bfu.javacourse.hw01arrays;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Spec;

import java.io.PrintWriter;
import java.util.concurrent.Callable;

@Command(
        name = "hw01-arrays",
        mixinStandardHelpOptions = true,
        version = "hw01-arrays 0.1.0-SNAPSHOT",
        description = "BFU Java course homework 01: primitive array tasks.",
        subcommands = {
                Hw01ArraysCli.Task01Command.class,
                Hw01ArraysCli.Task02Command.class,
                Hw01ArraysCli.Task03Command.class,
                Hw01ArraysCli.Task04Command.class,
                Hw01ArraysCli.Task05Command.class,
                Hw01ArraysCli.Task06Command.class,
                Hw01ArraysCli.Task07Command.class,
                Hw01ArraysCli.Task08Command.class,
                Hw01ArraysCli.Task09Command.class
                ,
                Hw01ArraysCli.Task10Command.class
        }
)
public final class Hw01ArraysCli implements Callable<Integer> {
    @Spec
    private CommandSpec spec;

    public static int execute(String[] args, PrintWriter out, PrintWriter err) {
        CommandLine commandLine = new CommandLine(new Hw01ArraysCli());
        commandLine.setOut(out);
        commandLine.setErr(err);
        commandLine.setParameterExceptionHandler(Hw01ArraysCli::handleParameterException);
        commandLine.setExecutionExceptionHandler(Hw01ArraysCli::handleExecutionException);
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

    @Command(name = "task01", description = "Print entered array elements in reverse order.")
    public static final class Task01Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ELEMENTS", description = "Comma-separated integer elements.")
        private String elementsText;

        @Override
        public Integer call() {
            int[] elements = IntegerArrayParser.parseArray("elements", elementsText);
            printLine(ArrayOutputFormatter.formatIntArray(ArrayTasks.reverse(elements)));
            return 0;
        }
    }

    @Command(name = "task02", description = "Print the sum, product, and arithmetic mean of the entered array.")
    public static final class Task02Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ELEMENTS", description = "Comma-separated integer elements.")
        private String elementsText;

        @Override
        public Integer call() {
            int[] elements = IntegerArrayParser.parseArray("elements", elementsText);
            printLine(ArrayOutputFormatter.formatStatistics(ArrayTasks.statistics(elements)));
            return 0;
        }
    }

    @Command(name = "task03", description = "Print only the positive even elements from the entered array.")
    public static final class Task03Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ELEMENTS", description = "Comma-separated integer elements.")
        private String elementsText;

        @Override
        public Integer call() {
            int[] elements = IntegerArrayParser.parseArray("elements", elementsText);
            printLine(ArrayOutputFormatter.formatIntArray(ArrayTasks.positiveEvenElements(elements)));
            return 0;
        }
    }

    @Command(name = "task04", description = "Print the multiples of 3 and the multiples of 5 in separate arrays.")
    public static final class Task04Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ELEMENTS", description = "Comma-separated integer elements.")
        private String elementsText;

        @Override
        public Integer call() {
            int[] elements = IntegerArrayParser.parseArray("elements", elementsText);
            printLine(ArrayOutputFormatter.formatMultiples(ArrayTasks.multiplesOfThreeAndFive(elements)));
            return 0;
        }
    }

    @Command(name = "task05", description = "Count how many times each entered element occurs.")
    public static final class Task05Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ELEMENTS", description = "Comma-separated integer elements.")
        private String elementsText;

        @Override
        public Integer call() {
            int[] elements = IntegerArrayParser.parseArray("elements", elementsText);
            printLine(ArrayOutputFormatter.formatOccurrences(ArrayTasks.occurrenceCounts(elements)));
            return 0;
        }
    }

    @Command(name = "task06", description = "Print the minimum and maximum element from the entered array.")
    public static final class Task06Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ELEMENTS", description = "Comma-separated integer elements.")
        private String elementsText;

        @Override
        public Integer call() {
            int[] elements = IntegerArrayParser.parseArray("elements", elementsText);
            printLine(ArrayOutputFormatter.formatExtrema(ArrayTasks.extrema(elements)));
            return 0;
        }
    }

    @Command(name = "task07", description = "Build an array of sums from two 10-element arrays.")
    public static final class Task07Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "FIRST", description = "First comma-separated array with exactly 10 integers.")
        private String firstArrayText;

        @Parameters(index = "1", paramLabel = "SECOND", description = "Second comma-separated array with exactly 10 integers.")
        private String secondArrayText;

        @Override
        public Integer call() {
            int[] first = IntegerArrayParser.parseArrayWithExactLength("first array", firstArrayText, 10);
            int[] second = IntegerArrayParser.parseArrayWithExactLength("second array", secondArrayText, 10);
            printLine(ArrayOutputFormatter.formatIntArray(ArrayTasks.pairwiseSums(first, second)));
            return 0;
        }
    }

    @Command(name = "task08", description = "Count how many prime numbers are in the entered array.")
    public static final class Task08Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ELEMENTS", description = "Comma-separated integer elements.")
        private String elementsText;

        @Override
        public Integer call() {
            int[] elements = IntegerArrayParser.parseArray("elements", elementsText);
            printLine(Integer.toString(ArrayTasks.countPrimeNumbers(elements)));
            return 0;
        }
    }

    @Command(name = "task09", description = "Replace every entered even number with zero and print the result.")
    public static final class Task09Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ELEMENTS", description = "Comma-separated integer elements.")
        private String elementsText;

        @Override
        public Integer call() {
            int[] elements = IntegerArrayParser.parseArray("elements", elementsText);
            printLine(ArrayOutputFormatter.formatIntArray(ArrayTasks.replaceEvenNumbersWithZero(elements)));
            return 0;
        }
    }

    @Command(name = "task10", description = "Build a 5-element array from sums of neighboring pairs in a 10-element array.")
    public static final class Task10Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "ELEMENTS", description = "Comma-separated array with exactly 10 integers.")
        private String elementsText;

        @Override
        public Integer call() {
            int[] elements = IntegerArrayParser.parseArrayWithExactLength("elements", elementsText, 10);
            printLine(ArrayOutputFormatter.formatIntArray(ArrayTasks.adjacentPairSums(elements)));
            return 0;
        }
    }
}
