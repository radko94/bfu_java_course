package edu.bfu.javacourse.hw06inheritance;

import edu.bfu.javacourse.hw06inheritance.atom.AtomCatalog;
import edu.bfu.javacourse.hw06inheritance.figure.FigureSamples;
import edu.bfu.javacourse.hw06inheritance.planet.PlanetCatalog;
import edu.bfu.javacourse.hw06inheritance.worker.WorkerSamples;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Spec;

import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.Callable;

@Command(
        name = "hw06-inheritance",
        mixinStandardHelpOptions = true,
        version = "hw06-inheritance 0.1.0-SNAPSHOT",
        description = "BFU Java course homework 06: single inheritance hierarchies.",
        subcommands = {
                Hw06InheritanceCli.Task01Command.class,
                Hw06InheritanceCli.Task02Command.class,
                Hw06InheritanceCli.Task03Command.class,
                Hw06InheritanceCli.Task04Command.class
        }
)
public final class Hw06InheritanceCli implements Callable<Integer> {
    @Spec
    private CommandSpec spec;

    public static int execute(String[] args, PrintWriter out, PrintWriter err) {
        CommandLine commandLine = new CommandLine(new Hw06InheritanceCli());
        commandLine.setOut(out);
        commandLine.setErr(err);
        commandLine.setParameterExceptionHandler(Hw06InheritanceCli::handleParameterException);
        commandLine.setExecutionExceptionHandler(Hw06InheritanceCli::handleExecutionException);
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

    @Command(name = "task01", description = "Print ten derived chemical elements.")
    static final class Task01Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLines(AtomCatalog.defaultElements().stream().map(atom -> atom.show()).toList());
            return 0;
        }
    }

    @Command(name = "task02", description = "Print area and perimeter for ten derived figures.")
    static final class Task02Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLines(FigureSamples.defaults().stream().map(figure -> figure.show()).toList());
            return 0;
        }
    }

    @Command(name = "task03", description = "Print the eight planets in the Solar System.")
    static final class Task03Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLines(PlanetCatalog.solarSystem().stream().map(planet -> planet.show()).toList());
            return 0;
        }
    }

    @Command(name = "task04", description = "Print five derived worker roles.")
    static final class Task04Command extends AbstractTaskCommand {
        @Override
        public Integer call() {
            printLines(WorkerSamples.defaults().stream().map(worker -> worker.show()).toList());
            return 0;
        }
    }
}
