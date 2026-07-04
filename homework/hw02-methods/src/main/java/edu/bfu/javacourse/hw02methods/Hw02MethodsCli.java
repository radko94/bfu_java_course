package edu.bfu.javacourse.hw02methods;

import edu.bfu.javacourse.hw02methods.task01.Triangle;
import edu.bfu.javacourse.hw02methods.task03.Employee;
import edu.bfu.javacourse.hw02methods.task02.Point;
import edu.bfu.javacourse.hw02methods.task05.Order;
import edu.bfu.javacourse.hw02methods.task04.Trip;
import edu.bfu.javacourse.hw02methods.task06.Equation;
import edu.bfu.javacourse.hw02methods.task07.Triplet;
import edu.bfu.javacourse.hw02methods.task08.Average;
import edu.bfu.javacourse.hw02methods.task10.Series;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Spec;

import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.concurrent.Callable;

@Command(
        name = "hw02-methods",
        mixinStandardHelpOptions = true,
        version = "hw02-methods 0.1.0-SNAPSHOT",
        description = "BFU Java course homework 02: method-focused tasks owned by Worker B.",
        subcommands = {
                Hw02MethodsCli.Task01Command.class,
                Hw02MethodsCli.Task02Command.class,
                Hw02MethodsCli.Task03Command.class,
                Hw02MethodsCli.Task04Command.class,
                Hw02MethodsCli.Task05Command.class,
                Hw02MethodsCli.Task06Command.class,
                Hw02MethodsCli.Task07Command.class,
                Hw02MethodsCli.Task08Command.class,
                Hw02MethodsCli.Task10Command.class
        }
)
public final class Hw02MethodsCli implements Callable<Integer> {
    @Spec
    private CommandSpec spec;

    public static int execute(String[] args, PrintWriter out, PrintWriter err) {
        CommandLine commandLine = new CommandLine(new Hw02MethodsCli());
        commandLine.setOut(out);
        commandLine.setErr(err);
        commandLine.setParameterExceptionHandler(Hw02MethodsCli::handleParameterException);
        commandLine.setExecutionExceptionHandler(Hw02MethodsCli::handleExecutionException);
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

    @Command(name = "task01", description = "Calculate a triangle area from side and height.")
    public static final class Task01Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "A", description = "Triangle side length.")
        private String sideText;

        @Parameters(index = "1", paramLabel = "H", description = "Triangle height to the chosen side.")
        private String heightText;

        @Override
        public Integer call() {
            double side = CliValueParser.parseDouble("a", sideText);
            double height = CliValueParser.parseDouble("h", heightText);
            printLine(OutputFormats.formatDouble(Triangle.area(side, height)));
            return 0;
        }
    }

    @Command(name = "task02", description = "Compute the distance between two points.")
    public static final class Task02Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "X1", description = "x coordinate of the first point.")
        private String x1Text;

        @Parameters(index = "1", paramLabel = "Y1", description = "y coordinate of the first point.")
        private String y1Text;

        @Parameters(index = "2", paramLabel = "X2", description = "x coordinate of the second point.")
        private String x2Text;

        @Parameters(index = "3", paramLabel = "Y2", description = "y coordinate of the second point.")
        private String y2Text;

        @Override
        public Integer call() {
            double x1 = CliValueParser.parseDouble("x1", x1Text);
            double y1 = CliValueParser.parseDouble("y1", y1Text);
            double x2 = CliValueParser.parseDouble("x2", x2Text);
            double y2 = CliValueParser.parseDouble("y2", y2Text);
            printLine(OutputFormats.formatDouble(Point.distance(x1, y1, x2, y2)));
            return 0;
        }
    }

    @Command(name = "task03", description = "Print employee information.")
    public static final class Task03Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "FIRST_NAME", description = "Employee first name.")
        private String firstName;

        @Parameters(index = "1", paramLabel = "LAST_NAME", description = "Employee last name.")
        private String lastName;

        @Parameters(index = "2", paramLabel = "AGE", description = "Employee age as a non-negative integer.")
        private String ageText;

        @Parameters(index = "3", paramLabel = "POSITION", description = "Employee position.")
        private String position;

        @Override
        public Integer call() {
            int age = CliValueParser.parseNonNegativeInteger("age", ageText);
            printLine(Employee.formatEmployee(firstName, lastName, age, position));
            return 0;
        }
    }

    @Command(name = "task04", description = "Calculate the price of a trip.")
    public static final class Task04Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "DAYS", description = "Positive integer number of stay days.")
        private String daysText;

        @Parameters(index = "1", paramLabel = "BEDS", description = "Positive integer number of beds in the room.")
        private String bedsText;

        @Parameters(index = "2", paramLabel = "TICKET", description = "Non-negative one-way ticket price.")
        private String ticketText;

        @Override
        public Integer call() {
            int days = CliValueParser.parsePositiveInteger("days", daysText);
            int beds = CliValueParser.parsePositiveInteger("beds", bedsText);
            BigDecimal ticketPrice = CliValueParser.parseNonNegativeDecimal("ticket", ticketText);
            printLine(OutputFormats.formatBigDecimal(Trip.calcPrice(days, beds, ticketPrice)));
            return 0;
        }
    }

    @Command(name = "task05", description = "Calculate the price of a food order.")
    public static final class Task05Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "PIZZA_PRICE", description = "Non-negative pizza unit price.")
        private String pizzaPriceText;

        @Parameters(index = "1", paramLabel = "PIZZA_AMOUNT", description = "Non-negative pizza quantity.")
        private String pizzaAmountText;

        @Parameters(index = "2", paramLabel = "DRINK_PRICE", description = "Non-negative drink unit price.")
        private String drinkPriceText;

        @Parameters(index = "3", paramLabel = "DRINKS_AMOUNT", description = "Non-negative drink quantity.")
        private String drinksAmountText;

        @Override
        public Integer call() {
            BigDecimal pizzaPrice = CliValueParser.parseNonNegativeDecimal("pizza_price", pizzaPriceText);
            int pizzaAmount = CliValueParser.parseNonNegativeInteger("pizza_amount", pizzaAmountText);
            BigDecimal drinkPrice = CliValueParser.parseNonNegativeDecimal("drink_price", drinkPriceText);
            int drinksAmount = CliValueParser.parseNonNegativeInteger("drinks_amount", drinksAmountText);
            printLine(OutputFormats.formatBigDecimal(
                    Order.calcPrice(pizzaPrice, pizzaAmount, drinkPrice, drinksAmount)
            ));
            return 0;
        }
    }

    @Command(name = "task06", description = "Construct a quadratic equation from its Vieta roots.")
    public static final class Task06Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "P", description = "First root.")
        private String pText;

        @Parameters(index = "1", paramLabel = "Q", description = "Second root.")
        private String qText;

        @Override
        public Integer call() {
            BigDecimal p = CliValueParser.parseDecimal("p", pText);
            BigDecimal q = CliValueParser.parseDecimal("q", qText);
            printLine(Equation.makeEquation(p, q));
            return 0;
        }
    }

    @Command(name = "task07", description = "Check whether three numbers form a Pythagorean triplet.")
    public static final class Task07Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "A", description = "First value.")
        private String aText;

        @Parameters(index = "1", paramLabel = "B", description = "Second value.")
        private String bText;

        @Parameters(index = "2", paramLabel = "C", description = "Third value, treated as the hypotenuse position.")
        private String cText;

        @Override
        public Integer call() {
            BigDecimal a = CliValueParser.parseDecimal("a", aText);
            BigDecimal b = CliValueParser.parseDecimal("b", bText);
            BigDecimal c = CliValueParser.parseDecimal("c", cText);
            printLine(OutputFormats.formatBoolean(Triplet.checkP(a, b, c)));
            return 0;
        }
    }

    @Command(name = "task08", description = "Check whether two 10-element arrays have equal arithmetic means.")
    public static final class Task08Command extends AbstractTaskCommand {
        @Option(names = "--arr1", required = true, description = "First array as 10 comma-separated numbers.")
        private String arr1Text;

        @Option(names = "--arr2", required = true, description = "Second array as 10 comma-separated numbers.")
        private String arr2Text;

        @Override
        public Integer call() {
            BigDecimal[] arr1 = CliValueParser.parseTenElementDecimalArray("arr1", arr1Text);
            BigDecimal[] arr2 = CliValueParser.parseTenElementDecimalArray("arr2", arr2Text);
            printLine(OutputFormats.formatBoolean(Average.checkAverage(arr1, arr2)));
            return 0;
        }
    }

    @Command(name = "task10", description = "Recursively compute the nth element of the three-term series.")
    public static final class Task10Command extends AbstractTaskCommand {
        @Parameters(index = "0", paramLabel = "N", description = "Positive integer sequence index, starting from 1.")
        private String nText;

        @Override
        public Integer call() {
            int n = CliValueParser.parsePositiveInteger("n", nText);
            printLine(Series.series(n).toString());
            return 0;
        }
    }
}
