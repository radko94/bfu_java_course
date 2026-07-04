package edu.bfu.javacourse.library;

import edu.bfu.javacourse.library.cli.LibraryConsole;
import edu.bfu.javacourse.library.service.Administration;
import java.io.PrintWriter;
import java.io.Reader;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.Objects;
import java.util.function.Function;

public final class LibraryApplication {

    private static final Path DEFAULT_DATA_DIRECTORY = Path.of("course-project", "data");

    private final Function<Path, Administration> administrationFactory;

    public LibraryApplication() {
        this(Administration::new);
    }

    public LibraryApplication(Function<Path, Administration> administrationFactory) {
        this.administrationFactory = Objects.requireNonNull(
            administrationFactory,
            "administrationFactory"
        );
    }

    public int run(String[] args, Reader input, PrintWriter out, PrintWriter err) {
        final Options options;
        try {
            options = parse(args);
        } catch (UsageException exception) {
            err.println(exception.getMessage());
            err.println("Use --help to see valid startup options.");
            err.flush();
            return 2;
        }

        if (options.help()) {
            printHelp(out);
            return 0;
        }

        final Administration administration;
        try {
            administration = administrationFactory.apply(options.dataDirectory());
            administration.initialize();
        } catch (LibraryException exception) {
            err.println(exception.getMessage());
            err.flush();
            return 1;
        }

        LibraryConsole console = new LibraryConsole(administration, input, out, err);
        if (options.administratorToInitialize() != null) {
            return console.initializeAdministrator(options.administratorToInitialize());
        }
        return console.run();
    }

    private static Options parse(String[] args) {
        Path dataDirectory = DEFAULT_DATA_DIRECTORY;
        String administrator = null;
        boolean help = false;

        for (int index = 0; index < args.length; index++) {
            switch (args[index]) {
                case "--help", "-h" -> help = true;
                case "--data-dir" -> {
                    String value = requiredValue(args, ++index, "--data-dir");
                    try {
                        dataDirectory = Path.of(value);
                    } catch (InvalidPathException exception) {
                        throw new UsageException(
                            "Invalid --data-dir value '" + value + "'. Provide a valid filesystem path."
                        );
                    }
                }
                case "--init-admin" ->
                    administrator = requiredValue(args, ++index, "--init-admin");
                default -> throw new UsageException(
                    "Unknown startup option '" + args[index] + "'."
                );
            }
        }
        return new Options(dataDirectory, administrator, help);
    }

    private static String requiredValue(String[] args, int index, String option) {
        if (index >= args.length || args[index].startsWith("--")) {
            throw new UsageException(
                "Missing value for " + option + ". Provide a value after the option."
            );
        }
        return args[index];
    }

    private static void printHelp(PrintWriter out) {
        out.println("Usage: java -jar virtual-library.jar [options]");
        out.println();
        out.println("Options:");
        out.println("  --data-dir <path>      Runtime data directory");
        out.println("  --init-admin <name>    Create an administrator and exit");
        out.println("  -h, --help             Show this help");
        out.flush();
    }

    private record Options(
        Path dataDirectory,
        String administratorToInitialize,
        boolean help
    ) {
    }

    private static final class UsageException extends RuntimeException {

        private UsageException(String message) {
            super(message);
        }
    }
}
