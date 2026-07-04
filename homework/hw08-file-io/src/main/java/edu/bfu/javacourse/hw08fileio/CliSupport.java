package edu.bfu.javacourse.hw08fileio;

import java.io.PrintWriter;
import java.io.Writer;
import picocli.CommandLine;

final class CliSupport {

    private static final int ERROR_EXIT_CODE = 2;

    private CliSupport() {
    }

    static CommandLine createCommandLine(Hw08FileIoCli cli, Writer out, Writer err) {
        CommandLine commandLine = new CommandLine(cli);
        commandLine.setOut(new PrintWriter(out, true));
        commandLine.setErr(new PrintWriter(err, true));
        commandLine.setParameterExceptionHandler((exception, args) -> {
            commandLine.getErr().println(exception.getMessage());
            return ERROR_EXIT_CODE;
        });
        commandLine.setExecutionExceptionHandler((exception, cmd, parseResult) -> {
            if (exception instanceof ValidationException validationException) {
                cmd.getErr().println(validationException.getMessage());
                return ERROR_EXIT_CODE;
            }

            cmd.getErr().println("Runtime failure: " + exception.getMessage());
            return 1;
        });
        return commandLine;
    }
}
