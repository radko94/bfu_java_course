package edu.bfu.javacourse.hw05arraylist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw05arraylist.task01.PivotListSplitter;
import edu.bfu.javacourse.hw05arraylist.task02.QuadraticFormulaListGenerator;
import edu.bfu.javacourse.hw05arraylist.task03.PowersOfTwoGenerator;
import edu.bfu.javacourse.hw05arraylist.task04.RepeatedValueInjector;
import edu.bfu.javacourse.hw05arraylist.task05.StudentCatalog;
import edu.bfu.javacourse.hw05arraylist.task05.StudentCsvFileLoader;
import edu.bfu.javacourse.hw05arraylist.task05.model.Student;
import edu.bfu.javacourse.hw05arraylist.task06.BookCatalog;
import edu.bfu.javacourse.hw05arraylist.task06.BookCsvFileLoader;
import edu.bfu.javacourse.hw05arraylist.task06.model.Book;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Hw05ArrayListTasksTest {

    private final PivotListSplitter splitter = new PivotListSplitter();
    private final QuadraticFormulaListGenerator formulaGenerator = new QuadraticFormulaListGenerator();
    private final PowersOfTwoGenerator powersOfTwoGenerator = new PowersOfTwoGenerator();
    private final RepeatedValueInjector injector = new RepeatedValueInjector();
    private final StudentCatalog studentCatalog = new StudentCatalog();
    private final StudentCsvFileLoader studentLoader = new StudentCsvFileLoader();
    private final BookCatalog bookCatalog = new BookCatalog();
    private final BookCsvFileLoader bookLoader = new BookCsvFileLoader();

    @Test
    void task01SplitsAroundFirstPivotOnly() {
        var split = splitter.splitAroundFirstPivot(List.of(1, 4, 7, 6, 7, 2), 7);

        assertEquals(List.of(1, 4), split.beforePivot());
        assertEquals(List.of(6, 7, 2), split.afterPivot());
    }

    @Test
    void task01RejectsMissingPivot() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> splitter.splitAroundFirstPivot(List.of(1, 2, 3), 7)
        );

        assertEquals(
            "Pivot value '7' was not found in the list. Provide a pivot that exists in the input list.",
            exception.getMessage()
        );
    }

    @Test
    void task02GeneratesFormulaValues() {
        assertEquals(List.of(-2L, 0L, 0L, -2L, -6L), formulaGenerator.generate(4));
    }

    @Test
    void task02RejectsNegativeUpperBound() {
        ValidationException exception = assertThrows(ValidationException.class, () -> formulaGenerator.generate(-1));
        assertEquals("Invalid n value '-1'. Expected a non-negative integer.", exception.getMessage());
    }

    @Test
    void task03GeneratesPowersOfTwo() {
        assertEquals(
            List.of(
                BigInteger.ONE,
                BigInteger.valueOf(2),
                BigInteger.valueOf(4),
                BigInteger.valueOf(8),
                BigInteger.valueOf(16)
            ),
            powersOfTwoGenerator.generate(4)
        );
    }

    @Test
    void task03RejectsNegativeExponent() {
        ValidationException exception = assertThrows(ValidationException.class, () -> powersOfTwoGenerator.generate(-1));
        assertEquals("Invalid exponent value '-1'. Expected a non-negative integer.", exception.getMessage());
    }

    @Test
    void task04InjectsRepeatedValueBeforeEachElement() {
        assertEquals(List.of(2, 1, 2, 3, 2, 2), injector.injectBeforeEach(List.of(1, 3, 2), 2));
    }

    @Test
    void task05FindsAllStudentsWithDuplicateName() {
        List<Student> matches = studentCatalog.findByExactName(
            List.of(
                new Student("Maria Petrova", 20, 5.5, "female"),
                new Student("Ivan Ivanov", 21, 4.5, "male"),
                new Student("Maria Petrova", 22, 6.0, "female")
            ),
            "Maria Petrova"
        );

        assertEquals(2, matches.size());
        assertEquals("Student{name='Maria Petrova', age=20, grade=5.5, gender='female'}", matches.get(0).showStudent());
        assertEquals("Student{name='Maria Petrova', age=22, grade=6, gender='female'}", matches.get(1).showStudent());
    }

    @Test
    void task05ReturnsEmptyListForMissingName() {
        assertIterableEquals(List.of(), studentCatalog.findByExactName(List.of(), "Unknown"));
    }

    @Test
    void task05RejectsBlankSearchName() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> studentCatalog.findByExactName(List.of(), " ")
        );
        assertEquals("Invalid name value. Expected a non-blank student name.", exception.getMessage());
    }

    @Test
    void task05LoadsTenStudentsFromCsv(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("students.csv");
        Files.writeString(file, """
            Maria Petrova;20;5.75;female
            Ivan Ivanov;21;4.5;male
            Georgi Georgiev;19;5.0;male
            Elena Dimitrova;22;5.9;female
            Maria Petrova;23;4.8;female
            Petar Stoyanov;20;3.75;male
            Nikolay Kolev;24;5.4;male
            Desislava Ilieva;18;6.0;female
            Raya Todorova;21;4.2;female
            Martin Hristov;20;5.1;male
            """, StandardCharsets.UTF_8);

        List<Student> students = studentLoader.load(file);

        assertEquals(10, students.size());
        assertEquals("Ivan Ivanov", students.get(1).names());
    }

    @Test
    void task05RejectsWrongStudentCount(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("students.csv");
        Files.writeString(file, "Maria Petrova;20;5.75;female\n", StandardCharsets.UTF_8);

        ValidationException exception = assertThrows(ValidationException.class, () -> studentLoader.load(file));
        assertEquals(
            "Invalid student count '1' in '" + file + "'. Expected exactly 10 students.",
            exception.getMessage()
        );
    }

    @Test
    void task06LoadsAndListsBooks(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("books.csv");
        Files.writeString(file, """
            George Orwell;1984;1949
            Jane Austen;Pride and Prejudice;1813
            Fyodor Dostoevsky;Crime and Punishment;1866
            J. R. R. Tolkien;The Hobbit;1937
            Harper Lee;To Kill a Mockingbird;1960
            Mary Shelley;Frankenstein;1818
            Antoine de Saint-Exupery;The Little Prince;1943
            Miguel de Cervantes;Don Quixote;1605
            Herman Melville;Moby-Dick;1851
            Jules Verne;Journey to the Center of the Earth;1864
            """, StandardCharsets.UTF_8);

        List<Book> books = bookCatalog.listBooks(bookLoader.load(file));

        assertEquals(10, books.size());
        assertEquals("Book{author='George Orwell', title='1984', year=1949}", books.get(0).printInfo());
    }

    @Test
    void task06ReturnsDefensiveCopyForListedBooks() {
        List<Book> source = List.of(new Book("George Orwell", "1984", 1949));

        List<Book> listed = bookCatalog.listBooks(source);
        listed.add(new Book("Jane Austen", "Pride and Prejudice", 1813));

        assertEquals(1, source.size());
        assertEquals(2, listed.size());
    }

    @Test
    void task06RejectsMalformedBookRecord(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("books.csv");
        Files.writeString(file, """
            George Orwell;1984;1949
            Jane Austen;Pride and Prejudice
            Fyodor Dostoevsky;Crime and Punishment;1866
            J. R. R. Tolkien;The Hobbit;1937
            Harper Lee;To Kill a Mockingbird;1960
            Mary Shelley;Frankenstein;1818
            Antoine de Saint-Exupery;The Little Prince;1943
            Miguel de Cervantes;Don Quixote;1605
            Herman Melville;Moby-Dick;1851
            Jules Verne;Journey to the Center of the Earth;1864
            """, StandardCharsets.UTF_8);

        ValidationException exception = assertThrows(ValidationException.class, () -> bookLoader.load(file));
        assertEquals(
            "Invalid book record on line 2. Expected format 'author;title;year'.",
            exception.getMessage()
        );
    }
}
