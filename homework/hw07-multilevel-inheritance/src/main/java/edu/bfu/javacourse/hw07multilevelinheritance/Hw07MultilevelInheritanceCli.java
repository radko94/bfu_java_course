package edu.bfu.javacourse.hw07multilevelinheritance;

import edu.bfu.javacourse.hw07multilevelinheritance.account.AccountSamples;
import edu.bfu.javacourse.hw07multilevelinheritance.animal.AnimalSamples;
import edu.bfu.javacourse.hw07multilevelinheritance.vessel.VesselSamples;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Spec;

import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.Callable;

@Command(
        name = "hw07-multilevel-inheritance",
        mixinStandardHelpOptions = true,
        version = "hw07-multilevel-inheritance 0.1.0-SNAPSHOT",
        description = "BFU Java course homework 07: multilevel inheritance in valid Java form.",
        subcommands = {
                Hw07MultilevelInheritanceCli.Task01Command.class,
                Hw07MultilevelInheritanceCli.Task02Command.class,
                Hw07MultilevelInheritanceCli.Task03Command.class
        }
)
public final class Hw07MultilevelInheritanceCli implements Callable<Integer> {
    @Spec
    private CommandSpec spec;

    public static int execute(String[] args, PrintWriter out, PrintWriter err) {
        CommandLine commandLine = new CommandLine(new Hw07MultilevelInheritanceCli());
        commandLine.setOut(out);
        commandLine.setErr(err);
        commandLine.setParameterExceptionHandler(Hw07MultilevelInheritanceCli::handleParameterException);
        commandLine.setExecutionExceptionHandler(Hw07MultilevelInheritanceCli::handleExecutionException);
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

        protected void printLines(List<String> lines) {
            PrintWriter out = spec.commandLine().getOut();
            lines.forEach(out::println);
        }
    }

    @Command(name = "task01", description = "Print the cat breed hierarchy.")
    static final class Task01Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLines(AnimalSamples.defaults().stream().map(animal -> animal.show()).toList());
            return 0;
        }
    }

    @Command(name = "task02", description = "Print account details and execute deposit and pay operations.")
    static final class Task02Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLines(AccountSamples.demonstrationOutput());
            return 0;
        }
    }

    @Command(name = "task03", description = "Print cargo and passenger ship hierarchies.")
    static final class Task03Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLines(VesselSamples.defaults().stream().map(vessel -> vessel.show()).toList());
            return 0;
        }
    }
}
