package edu.bfu.javacourse.hw05arraylist;

import edu.bfu.javacourse.hw05arraylist.task01.PivotListSplitter;
import edu.bfu.javacourse.hw05arraylist.task01.PivotSplitResult;
import edu.bfu.javacourse.hw05arraylist.task02.QuadraticFormulaListGenerator;
import edu.bfu.javacourse.hw05arraylist.task03.PowersOfTwoGenerator;
import edu.bfu.javacourse.hw05arraylist.task04.RepeatedValueInjector;
import edu.bfu.javacourse.hw05arraylist.task05.StudentCatalog;
import edu.bfu.javacourse.hw05arraylist.task05.StudentCsvFileLoader;
import edu.bfu.javacourse.hw05arraylist.task05.model.Student;
import edu.bfu.javacourse.hw05arraylist.task06.BookCatalog;
import edu.bfu.javacourse.hw05arraylist.task06.BookCsvFileLoader;
import edu.bfu.javacourse.hw05arraylist.task06.model.Book;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Spec;
import picocli.CommandLine.Model.CommandSpec;

@Command(
    name = "hw05-arraylist",
    mixinStandardHelpOptions = true,
    subcommands = {
        Hw05ArrayListCli.Task01Command.class,
        Hw05ArrayListCli.Task02Command.class,
        Hw05ArrayListCli.Task03Command.class,
        Hw05ArrayListCli.Task04Command.class,
        Hw05ArrayListCli.Task05Command.class,
        Hw05ArrayListCli.Task06Command.class
    },
    description = "Runnable solutions for the hw05 ArrayList tasks."
)
public final class Hw05ArrayListCli implements Callable<Integer> {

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

    @Command(name = "task01", description = "Split a list before and after the first pivot occurrence.")
    static final class Task01Command implements Callable<Integer> {

        private final IntegerListParser parser = new IntegerListParser();
        private final PivotListSplitter splitter = new PivotListSplitter();

        @Spec
        private CommandSpec spec;

        @Option(names = "--list", required = true, description = "Comma-separated list, optionally wrapped in braces.")
        private String rawList;

        @Option(names = "--pivot", required = true, description = "Pivot integer value.")
        private int pivot;

        @Override
        public Integer call() {
            ArrayList<Integer> values = parser.parse(rawList, "list");
            PivotSplitResult split = splitter.splitAroundFirstPivot(values, pivot);
            spec.commandLine().getOut().println(OutputFormats.formatList(split.beforePivot()));
            spec.commandLine().getOut().println(OutputFormats.formatList(split.afterPivot()));
            return 0;
        }
    }

    @Command(name = "task02", description = "Generate values of -x^2 + 3x - 2 from 0 to n.")
    static final class Task02Command implements Callable<Integer> {

        private final QuadraticFormulaListGenerator generator = new QuadraticFormulaListGenerator();

        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", description = "Upper bound n, inclusive.")
        private int n;

        @Override
        public Integer call() {
            spec.commandLine().getOut().println(OutputFormats.formatList(generator.generate(n)));
            return 0;
        }
    }

    @Command(name = "task03", description = "Generate powers of two from 2^0 to 2^n.")
    static final class Task03Command implements Callable<Integer> {

        private final PowersOfTwoGenerator generator = new PowersOfTwoGenerator();

        @Spec
        private CommandSpec spec;

        @Parameters(index = "0", description = "Non-negative exponent n.")
        private int n;

        @Override
        public Integer call() {
            spec.commandLine().getOut().println(OutputFormats.formatList(generator.generate(n)));
            return 0;
        }
    }

    @Command(name = "task04", description = "Insert one repeated value before every list element.")
    static final class Task04Command implements Callable<Integer> {

        private final IntegerListParser parser = new IntegerListParser();
        private final RepeatedValueInjector injector = new RepeatedValueInjector();

        @Spec
        private CommandSpec spec;

        @Option(names = "--list", required = true, description = "Comma-separated list, optionally wrapped in braces.")
        private String rawList;

        @Option(names = "--value", required = true, description = "Repeated value to insert.")
        private int value;

        @Override
        public Integer call() {
            ArrayList<Integer> values = parser.parse(rawList, "list");
            spec.commandLine().getOut().println(OutputFormats.formatList(injector.injectBeforeEach(values, value)));
            return 0;
        }
    }

    @Command(name = "task05", description = "Load 10 students and search by exact name.")
    static final class Task05Command implements Callable<Integer> {

        private final StudentCsvFileLoader loader = new StudentCsvFileLoader();
        private final StudentCatalog catalog = new StudentCatalog();

        @Spec
        private CommandSpec spec;

        @Option(names = "--students", required = true, description = "Path to a semicolon-separated CSV file with 10 students.")
        private Path studentsPath;

        @Option(names = "--name", required = true, description = "Exact student name to search for.")
        private String name;

        @Override
        public Integer call() throws IOException {
            List<Student> students = loader.load(studentsPath);
            List<Student> matches = catalog.findByExactName(students, name);
            if (matches.isEmpty()) {
                spec.commandLine().getOut().println("No students found with name '" + name + "'.");
                return 0;
            }

            for (Student student : matches) {
                spec.commandLine().getOut().println(student.showStudent());
            }
            return 0;
        }
    }

    @Command(name = "task06", description = "Load and print 10 books.")
    static final class Task06Command implements Callable<Integer> {

        private final BookCsvFileLoader loader = new BookCsvFileLoader();
        private final BookCatalog catalog = new BookCatalog();

        @Spec
        private CommandSpec spec;

        @Option(names = "--books", required = true, description = "Path to a semicolon-separated CSV file with 10 books.")
        private Path booksPath;

        @Override
        public Integer call() throws IOException {
            List<Book> books = loader.load(booksPath);
            for (Book book : catalog.listBooks(books)) {
                spec.commandLine().getOut().println(book.printInfo());
            }
            return 0;
        }
    }
}
