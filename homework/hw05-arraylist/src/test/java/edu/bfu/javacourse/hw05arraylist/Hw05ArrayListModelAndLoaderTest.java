package edu.bfu.javacourse.hw05arraylist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.bfu.javacourse.hw05arraylist.task05.StudentCatalog;
import edu.bfu.javacourse.hw05arraylist.task05.StudentCsvFileLoader;
import edu.bfu.javacourse.hw05arraylist.task05.model.Student;
import edu.bfu.javacourse.hw05arraylist.task06.BookCsvFileLoader;
import edu.bfu.javacourse.hw05arraylist.task06.model.Book;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Hw05ArrayListModelAndLoaderTest {

    private final StudentCatalog studentCatalog = new StudentCatalog();
    private final StudentCsvFileLoader studentLoader = new StudentCsvFileLoader();
    private final BookCsvFileLoader bookLoader = new BookCsvFileLoader();

    @Test
    void studentRejectsInvalidFieldValues() {
        ValidationException nullName = assertThrows(
            ValidationException.class,
            () -> new Student(null, 20, 5.5, "female")
        );
        ValidationException blankName = assertThrows(
            ValidationException.class,
            () -> new Student(" ", 20, 5.5, "female")
        );
        ValidationException negativeAge = assertThrows(
            ValidationException.class,
            () -> new Student("Maria", -1, 5.5, "female")
        );
        ValidationException negativeGrade = assertThrows(
            ValidationException.class,
            () -> new Student("Maria", 20, -1.0, "female")
        );
        ValidationException invalidGrade = assertThrows(
            ValidationException.class,
            () -> new Student("Maria", 20, Double.NaN, "female")
        );
        ValidationException nullGender = assertThrows(
            ValidationException.class,
            () -> new Student("Maria", 20, 5.5, null)
        );
        ValidationException blankGender = assertThrows(
            ValidationException.class,
            () -> new Student("Maria", 20, 5.5, "")
        );

        assertEquals("Invalid student name value. Expected a non-blank name.", nullName.getMessage());
        assertEquals("Invalid student name value. Expected a non-blank name.", blankName.getMessage());
        assertEquals("Invalid student age value '-1'. Expected a non-negative integer.", negativeAge.getMessage());
        assertEquals("Invalid student grade value '-1.0'. Expected a non-negative number.", negativeGrade.getMessage());
        assertEquals("Invalid student grade value 'NaN'. Expected a non-negative number.", invalidGrade.getMessage());
        assertEquals("Invalid student gender value. Expected a non-blank gender.", nullGender.getMessage());
        assertEquals("Invalid student gender value. Expected a non-blank gender.", blankGender.getMessage());
    }

    @Test
    void studentFormatsGradeWithoutTrailingZeros() {
        Student student = new Student("Maria Petrova", 20, 6.0, "female");

        assertEquals("Student{name='Maria Petrova', age=20, grade=6, gender='female'}", student.showStudent());
    }

    @Test
    void studentCatalogRejectsNullSearchName() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> studentCatalog.findByExactName(List.of(), null)
        );

        assertEquals("Invalid name value. Expected a non-blank student name.", exception.getMessage());
    }

    @Test
    void studentLoaderRejectsMissingPath() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> studentLoader.load(null)
        );

        assertEquals("Missing students file path. Provide a readable CSV file path.", exception.getMessage());
    }

    @Test
    void studentLoaderRejectsMissingFile(@TempDir Path tempDir) {
        Path file = tempDir.resolve("missing.csv");

        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> studentLoader.load(file)
        );

        assertEquals(
            "Students file '" + file + "' was not found. Provide an existing CSV file.",
            exception.getMessage()
        );
    }

    @Test
    void studentLoaderRejectsMalformedRecord(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("students.csv");
        Files.writeString(file, """
            Maria Petrova;20;5.75;female
            Ivan Ivanov;21;4.5
            Georgi Georgiev;19;5.0;male
            Elena Dimitrova;22;5.9;female
            Maria Petrova;23;4.8;female
            Petar Stoyanov;20;3.75;male
            Nikolay Kolev;24;5.4;male
            Desislava Ilieva;18;6.0;female
            Raya Todorova;21;4.2;female
            Martin Hristov;20;5.1;male
            """, StandardCharsets.UTF_8);

        ValidationException exception = assertThrows(ValidationException.class, () -> studentLoader.load(file));

        assertEquals(
            "Invalid student record on line 2. Expected format 'name;age;grade;gender'.",
            exception.getMessage()
        );
    }

    @Test
    void studentLoaderRejectsMalformedNumericValue(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("students.csv");
        Files.writeString(file, """
            Maria Petrova;20;5.75;female
            Ivan Ivanov;twenty-one;4.5;male
            Georgi Georgiev;19;5.0;male
            Elena Dimitrova;22;5.9;female
            Maria Petrova;23;4.8;female
            Petar Stoyanov;20;3.75;male
            Nikolay Kolev;24;5.4;male
            Desislava Ilieva;18;6.0;female
            Raya Todorova;21;4.2;female
            Martin Hristov;20;5.1;male
            """, StandardCharsets.UTF_8);

        ValidationException exception = assertThrows(ValidationException.class, () -> studentLoader.load(file));

        assertEquals(
            "Invalid numeric value on student line 2. Expected age as int and grade as decimal.",
            exception.getMessage()
        );
    }

    @Test
    void bookRejectsInvalidFieldValues() {
        ValidationException nullAuthor = assertThrows(
            ValidationException.class,
            () -> new Book(null, "Title", 2020)
        );
        ValidationException blankAuthor = assertThrows(
            ValidationException.class,
            () -> new Book(" ", "Title", 2020)
        );
        ValidationException nullTitle = assertThrows(
            ValidationException.class,
            () -> new Book("Author", null, 2020)
        );
        ValidationException blankTitle = assertThrows(
            ValidationException.class,
            () -> new Book("Author", "", 2020)
        );
        ValidationException invalidYear = assertThrows(
            ValidationException.class,
            () -> new Book("Author", "Title", 0)
        );

        assertEquals("Invalid book author value. Expected a non-blank author.", nullAuthor.getMessage());
        assertEquals("Invalid book author value. Expected a non-blank author.", blankAuthor.getMessage());
        assertEquals("Invalid book title value. Expected a non-blank title.", nullTitle.getMessage());
        assertEquals("Invalid book title value. Expected a non-blank title.", blankTitle.getMessage());
        assertEquals("Invalid book year value '0'. Expected a positive integer.", invalidYear.getMessage());
    }

    @Test
    void bookLoaderRejectsMissingPath() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> bookLoader.load(null)
        );

        assertEquals("Missing books file path. Provide a readable CSV file path.", exception.getMessage());
    }

    @Test
    void bookLoaderRejectsMissingFile(@TempDir Path tempDir) {
        Path file = tempDir.resolve("missing.csv");

        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> bookLoader.load(file)
        );

        assertEquals(
            "Books file '" + file + "' was not found. Provide an existing CSV file.",
            exception.getMessage()
        );
    }

    @Test
    void bookLoaderRejectsWrongBookCount(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("books.csv");
        Files.writeString(file, "George Orwell;1984;1949\n", StandardCharsets.UTF_8);

        ValidationException exception = assertThrows(ValidationException.class, () -> bookLoader.load(file));

        assertEquals(
            "Invalid book count '1' in '" + file + "'. Expected exactly 10 books.",
            exception.getMessage()
        );
    }

    @Test
    void bookLoaderRejectsMalformedYear(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("books.csv");
        Files.writeString(file, """
            George Orwell;1984;1949
            Jane Austen;Pride and Prejudice;eighteen-thirteen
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
            "Invalid year value on book line 2. Expected a whole number year.",
            exception.getMessage()
        );
    }
}
