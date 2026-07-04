package edu.bfu.javacourse.hw04constructors;

import edu.bfu.javacourse.hw04constructors.task01.Rational;
import edu.bfu.javacourse.hw04constructors.task02.Point;
import edu.bfu.javacourse.hw04constructors.task03.Student;
import edu.bfu.javacourse.hw04constructors.task04.Triangle;
import edu.bfu.javacourse.hw04constructors.task05.Time;
import edu.bfu.javacourse.hw04constructors.task06.Date;
import edu.bfu.javacourse.hw04constructors.task07.Receipt;
import edu.bfu.javacourse.hw04constructors.task08.Laptop;
import edu.bfu.javacourse.hw04constructors.task09.Delivery;
import edu.bfu.javacourse.hw04constructors.task10.Ship;
import edu.bfu.javacourse.hw04constructors.task11.User;
import java.io.PrintWriter;
import java.util.concurrent.Callable;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Spec;
import picocli.CommandLine.Model.CommandSpec;

@Command(
        name = "hw04-constructors",
        mixinStandardHelpOptions = true,
        description = "Runs all tasks from the constructors homework module.",
        subcommands = {
                Hw04ConstructorsCli.Task01Command.class,
                Hw04ConstructorsCli.Task02Command.class,
                Hw04ConstructorsCli.Task03Command.class,
                Hw04ConstructorsCli.Task04Command.class,
                Hw04ConstructorsCli.Task05Command.class,
                Hw04ConstructorsCli.Task06Command.class,
                Hw04ConstructorsCli.Task07Command.class,
                Hw04ConstructorsCli.Task08Command.class,
                Hw04ConstructorsCli.Task09Command.class,
                Hw04ConstructorsCli.Task10Command.class,
                Hw04ConstructorsCli.Task11Command.class
        })
public final class Hw04ConstructorsCli implements Runnable {
    @Spec
    private CommandSpec spec;

    public static int execute(String[] args, PrintWriter out, PrintWriter err) {
        CommandLine commandLine = new CommandLine(new Hw04ConstructorsCli())
                .setOut(out)
                .setErr(err)
                .setParameterExceptionHandler((exception, unmatchedArgs) -> {
                    exception.getCommandLine().getErr().println(exception.getMessage());
                    exception.getCommandLine().getErr().println("Use --help for usage.");
                    return CommandLine.ExitCode.USAGE;
                })
                .setExecutionExceptionHandler((exception, commandLine1, parseResult) -> {
                    commandLine1.getErr().println(exception.getMessage());
                    return CommandLine.ExitCode.USAGE;
                });
        return commandLine.execute(args);
    }

    @Override
    public void run() {
        spec.commandLine().usage(spec.commandLine().getOut());
    }

    @Command(name = "task01", description = "Add and subtract two rational numbers.")
    static final class Task01Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "numerator1")
        private String numerator1;

        @Parameters(index = "1", paramLabel = "denominator1")
        private String denominator1;

        @Parameters(index = "2", paramLabel = "numerator2")
        private String numerator2;

        @Parameters(index = "3", paramLabel = "denominator2")
        private String denominator2;

        @Override
        public Integer call() {
            Rational first = new Rational(
                    CliParsers.parseInt(numerator1, "numerator1"),
                    CliParsers.parseInt(denominator1, "denominator1"));
            Rational second = new Rational(
                    CliParsers.parseInt(numerator2, "numerator2"),
                    CliParsers.parseInt(denominator2, "denominator2"));
            spec.commandLine().getOut().println("sum=" + first.add(second).format());
            spec.commandLine().getOut().println("difference=" + first.subtract(second).format());
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task02", description = "Compute the distance between two points.")
    static final class Task02Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "x1")
        private String x1;

        @Parameters(index = "1", paramLabel = "y1")
        private String y1;

        @Parameters(index = "2", paramLabel = "x2")
        private String x2;

        @Parameters(index = "3", paramLabel = "y2")
        private String y2;

        @Override
        public Integer call() {
            Point first = new Point(CliParsers.parseDouble(x1, "x1"), CliParsers.parseDouble(y1, "y1"));
            Point second = new Point(CliParsers.parseDouble(x2, "x2"), CliParsers.parseDouble(y2, "y2"));
            spec.commandLine().getOut().println(first.distanceTo(second));
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task03", description = "Print four students entered through command arguments.")
    static final class Task03Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(arity = "16", paramLabel = "students")
        private String[] values;

        @Override
        public Integer call() {
            for (int index = 0; index < values.length; index += 4) {
                Student student = new Student(
                        values[index],
                        values[index + 1],
                        CliParsers.parseDouble(values[index + 2], "grade" + ((index / 4) + 1)),
                        Gender.fromText(values[index + 3], "gender" + ((index / 4) + 1)));
                spec.commandLine().getOut().println(student.format());
            }
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task04", description = "Validate a triangle and print its measurements.")
    static final class Task04Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "a")
        private String a;

        @Parameters(index = "1", paramLabel = "b")
        private String b;

        @Parameters(index = "2", paramLabel = "c")
        private String c;

        @Override
        public Integer call() {
            Triangle triangle = new Triangle(
                    CliParsers.parseDouble(a, "a"),
                    CliParsers.parseDouble(b, "b"),
                    CliParsers.parseDouble(c, "c"));
            spec.commandLine().getOut().println(triangle.format());
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task05", description = "Validate a time and print it in a readable format.")
    static final class Task05Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "hour")
        private String hour;

        @Parameters(index = "1", paramLabel = "minute")
        private String minute;

        @Parameters(index = "2", paramLabel = "second")
        private String second;

        @Parameters(index = "3", paramLabel = "millisecond")
        private String millisecond;

        @Override
        public Integer call() {
            Time time = new Time(
                    CliParsers.parseInt(hour, "hour"),
                    CliParsers.parseInt(minute, "minute"),
                    CliParsers.parseInt(second, "second"),
                    CliParsers.parseInt(millisecond, "millisecond"));
            spec.commandLine().getOut().println(time.format());
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task06", description = "Validate a date and print it in a readable format.")
    static final class Task06Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "dayOfMonth")
        private String dayOfMonth;

        @Parameters(index = "1", paramLabel = "month")
        private String month;

        @Parameters(index = "2", paramLabel = "dayOfWeek")
        private String dayOfWeek;

        @Parameters(index = "3", paramLabel = "year")
        private String year;

        @Override
        public Integer call() {
            Date date = new Date(
                    CliParsers.parseInt(dayOfMonth, "dayOfMonth"),
                    CliParsers.parseInt(month, "month"),
                    CliParsers.parseInt(dayOfWeek, "dayOfWeek"),
                    CliParsers.parseInt(year, "year"));
            spec.commandLine().getOut().println(date.format());
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task07", description = "Create a receipt with a composed date and print it.")
    static final class Task07Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "day")
        private String day;

        @Parameters(index = "1", paramLabel = "month")
        private String month;

        @Parameters(index = "2", paramLabel = "year")
        private String year;

        @Parameters(index = "3", paramLabel = "amount")
        private String amount;

        @Parameters(index = "4", paramLabel = "tax")
        private String tax;

        @Override
        public Integer call() {
            edu.bfu.javacourse.hw04constructors.task07.Date date =
                    new edu.bfu.javacourse.hw04constructors.task07.Date(
                            CliParsers.parseInt(day, "day"),
                            CliParsers.parseInt(month, "month"),
                            CliParsers.parseInt(year, "year"));
            Receipt receipt = new Receipt(
                    date,
                    CliParsers.parseBigDecimal(amount, "amount"),
                    CliParsers.parseBigDecimal(tax, "tax"));
            spec.commandLine().getOut().println(receipt.format());
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task08", description = "Compare two laptops with RAM as the primary criterion.")
    static final class Task08Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "ram1")
        private String ram1;

        @Parameters(index = "1", paramLabel = "cpuClock1")
        private String cpuClock1;

        @Parameters(index = "2", paramLabel = "cpuModel1")
        private String cpuModel1;

        @Parameters(index = "3", paramLabel = "gpuModel1")
        private String gpuModel1;

        @Parameters(index = "4", paramLabel = "ram2")
        private String ram2;

        @Parameters(index = "5", paramLabel = "cpuClock2")
        private String cpuClock2;

        @Parameters(index = "6", paramLabel = "cpuModel2")
        private String cpuModel2;

        @Parameters(index = "7", paramLabel = "gpuModel2")
        private String gpuModel2;

        @Override
        public Integer call() {
            Laptop first = new Laptop(
                    CliParsers.parseInt(ram1, "ram1"),
                    CliParsers.parseDouble(cpuClock1, "cpuClock1"),
                    cpuModel1,
                    gpuModel1);
            Laptop second = new Laptop(
                    CliParsers.parseInt(ram2, "ram2"),
                    CliParsers.parseDouble(cpuClock2, "cpuClock2"),
                    cpuModel2,
                    gpuModel2);

            int comparison = first.comparePriorityTo(second);
            if (comparison > 0) {
                spec.commandLine().getOut().println("Laptop 1 is better.");
            } else if (comparison < 0) {
                spec.commandLine().getOut().println("Laptop 2 is better.");
            } else {
                spec.commandLine().getOut().println("The laptops are equivalent.");
            }
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task09", description = "Create a delivery and print all fields.")
    static final class Task09Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "packageWeight")
        private String packageWeight;

        @Parameters(index = "1", paramLabel = "packagePrice")
        private String packagePrice;

        @Parameters(index = "2", paramLabel = "isUrgent")
        private String isUrgent;

        @Override
        public Integer call() {
            Delivery delivery = new Delivery(
                    CliParsers.parseDouble(packageWeight, "packageWeight"),
                    CliParsers.parseDouble(packagePrice, "packagePrice"),
                    CliParsers.parseBoolean(isUrgent, "isUrgent"));
            spec.commandLine().getOut().println(delivery.print());
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task10", description = "Create a ship and print all fields.")
    static final class Task10Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "type")
        private String type;

        @Parameters(index = "1", paramLabel = "weight")
        private String weight;

        @Parameters(index = "2", paramLabel = "length")
        private String length;

        @Parameters(index = "3", paramLabel = "cargoType")
        private String cargoType;

        @Parameters(index = "4", paramLabel = "companyName")
        private String companyName;

        @Override
        public Integer call() {
            Ship ship = new Ship(
                    type,
                    CliParsers.parseDouble(weight, "weight"),
                    CliParsers.parseDouble(length, "length"),
                    cargoType,
                    companyName);
            spec.commandLine().getOut().println(ship.print());
            return CommandLine.ExitCode.OK;
        }
    }

    @Command(name = "task11", description = "Create a user and print all fields.")
    static final class Task11Command implements Callable<Integer> {
        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", paramLabel = "userName")
        private String userName;

        @Parameters(index = "1", paramLabel = "password")
        private String password;

        @Parameters(index = "2", paramLabel = "registrationDate")
        private String registrationDate;

        @Parameters(index = "3", paramLabel = "gender")
        private String gender;

        @Override
        public Integer call() {
            User user = new User(userName, password, registrationDate, Gender.fromText(gender, "gender"));
            spec.commandLine().getOut().println(user.print());
            return CommandLine.ExitCode.OK;
        }
    }
}
