package edu.bfu.javacourse.hw08fileio;

import edu.bfu.javacourse.hw08fileio.task01.PlaintextCredentialStore;
import edu.bfu.javacourse.hw08fileio.task02.SerializedUserStore;
import edu.bfu.javacourse.hw08fileio.task03.ObjectArchiveService;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedObject;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedPoint;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedStudent;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedTime;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;
import java.util.concurrent.Callable;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Spec;
import picocli.CommandLine.Model.CommandSpec;

@Command(
    name = "hw08-file-io",
    mixinStandardHelpOptions = true,
    subcommands = {
        Hw08FileIoCli.Task01RegisterCommand.class,
        Hw08FileIoCli.Task01LoginCommand.class,
        Hw08FileIoCli.Task02RegisterCommand.class,
        Hw08FileIoCli.Task02LoginCommand.class,
        Hw08FileIoCli.Task03WriteStudentCommand.class,
        Hw08FileIoCli.Task03WritePointCommand.class,
        Hw08FileIoCli.Task03WriteTimeCommand.class,
        Hw08FileIoCli.Task03ReadCommand.class
    },
    description = "Runnable solutions for the hw08 file I/O and serialization tasks."
)
public final class Hw08FileIoCli implements Callable<Integer> {

    @Spec
    private CommandSpec spec;

    public int execute(String[] args, Writer out, Writer err) {
        return CliSupport.createCommandLine(this, out, err).execute(args);
    }

    @Override
    public Integer call() {
        spec.commandLine().usage(spec.commandLine().getOut());
        return 0;
    }

    @Command(name = "task01-register", description = "Register a plaintext user using one file per username.")
    static final class Task01RegisterCommand implements Callable<Integer> {

        private final PlaintextCredentialStore store = new PlaintextCredentialStore();

        @Spec
        private CommandSpec spec;

        @Option(names = "--store-dir", required = true, description = "Directory where user files are stored.")
        private Path storeDir;

        @Option(names = "--username", required = true, description = "Username used as the file name.")
        private String username;

        @Option(names = "--password", required = true, description = "Password written to the file.")
        private String password;

        @Override
        public Integer call() throws IOException {
            store.register(storeDir, username, password);
            spec.commandLine().getOut().println("Registration successful.");
            return 0;
        }
    }

    @Command(name = "task01-login", description = "Log in against the plaintext user file.")
    static final class Task01LoginCommand implements Callable<Integer> {

        private final PlaintextCredentialStore store = new PlaintextCredentialStore();

        @Spec
        private CommandSpec spec;

        @Option(names = "--store-dir", required = true, description = "Directory where user files are stored.")
        private Path storeDir;

        @Option(names = "--username", required = true, description = "Username used as the file name.")
        private String username;

        @Option(names = "--password", required = true, description = "Password to compare with the stored value.")
        private String password;

        @Override
        public Integer call() throws IOException {
            store.login(storeDir, username, password);
            spec.commandLine().getOut().println("Login successful.");
            return 0;
        }
    }

    @Command(name = "task02-register", description = "Register a serialized User object.")
    static final class Task02RegisterCommand implements Callable<Integer> {

        private final SerializedUserStore store = new SerializedUserStore();

        @Spec
        private CommandSpec spec;

        @Option(names = "--store-dir", required = true, description = "Directory where serialized user files are stored.")
        private Path storeDir;

        @Option(names = "--nickname", required = true, description = "User nickname.")
        private String nickname;

        @Option(names = "--password", required = true, description = "User password.")
        private String password;

        @Override
        public Integer call() throws IOException {
            store.register(storeDir, nickname, password);
            spec.commandLine().getOut().println("Serialized registration successful.");
            return 0;
        }
    }

    @Command(name = "task02-login", description = "Log in against a serialized User object.")
    static final class Task02LoginCommand implements Callable<Integer> {

        private final SerializedUserStore store = new SerializedUserStore();

        @Spec
        private CommandSpec spec;

        @Option(names = "--store-dir", required = true, description = "Directory where serialized user files are stored.")
        private Path storeDir;

        @Option(names = "--nickname", required = true, description = "User nickname.")
        private String nickname;

        @Option(names = "--password", required = true, description = "User password.")
        private String password;

        @Override
        public Integer call() throws IOException {
            store.login(storeDir, nickname, password);
            spec.commandLine().getOut().println("Serialized login successful.");
            return 0;
        }
    }

    @Command(name = "task03-write-student", description = "Serialize a student-like object from earlier exercises.")
    static final class Task03WriteStudentCommand implements Callable<Integer> {

        private final ObjectArchiveService archiveService = new ObjectArchiveService();

        @Spec
        private CommandSpec spec;

        @Option(names = "--output", required = true, description = "Serialized output file.")
        private Path output;

        @Option(names = "--name", required = true, description = "Student name.")
        private String name;

        @Option(names = "--age", required = true, description = "Student age.")
        private int age;

        @Option(names = "--grade", required = true, description = "Student grade.")
        private double grade;

        @Option(names = "--gender", required = true, description = "Student gender.")
        private String gender;

        @Override
        public Integer call() throws IOException {
            archiveService.write(output, new ArchivedStudent(name, age, grade, gender));
            spec.commandLine().getOut().println("Archived student written to " + output + ".");
            return 0;
        }
    }

    @Command(name = "task03-write-point", description = "Serialize a point-like object from earlier exercises.")
    static final class Task03WritePointCommand implements Callable<Integer> {

        private final ObjectArchiveService archiveService = new ObjectArchiveService();

        @Spec
        private CommandSpec spec;

        @Option(names = "--output", required = true, description = "Serialized output file.")
        private Path output;

        @Option(names = "--x", required = true, description = "Point X coordinate.")
        private double x;

        @Option(names = "--y", required = true, description = "Point Y coordinate.")
        private double y;

        @Override
        public Integer call() throws IOException {
            archiveService.write(output, new ArchivedPoint(x, y));
            spec.commandLine().getOut().println("Archived point written to " + output + ".");
            return 0;
        }
    }

    @Command(name = "task03-write-time", description = "Serialize a time-like object from earlier exercises.")
    static final class Task03WriteTimeCommand implements Callable<Integer> {

        private final ObjectArchiveService archiveService = new ObjectArchiveService();

        @Spec
        private CommandSpec spec;

        @Option(names = "--output", required = true, description = "Serialized output file.")
        private Path output;

        @Option(names = "--hour", required = true, description = "Hour value.")
        private int hour;

        @Option(names = "--minute", required = true, description = "Minute value.")
        private int minute;

        @Option(names = "--second", required = true, description = "Second value.")
        private int second;

        @Option(names = "--millisecond", required = true, description = "Millisecond value.")
        private int millisecond;

        @Override
        public Integer call() throws IOException {
            archiveService.write(output, new ArchivedTime(hour, minute, second, millisecond));
            spec.commandLine().getOut().println("Archived time written to " + output + ".");
            return 0;
        }
    }

    @Command(name = "task03-read", description = "Read and print a previously serialized exercise object.")
    static final class Task03ReadCommand implements Callable<Integer> {

        private final ObjectArchiveService archiveService = new ObjectArchiveService();

        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", description = "Serialized input file.")
        private Path input;

        @Override
        public Integer call() throws IOException {
            ArchivedObject object = archiveService.read(input);
            spec.commandLine().getOut().println(object.describe());
            return 0;
        }
    }
}
