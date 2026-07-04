package edu.bfu.javacourse.hw05arraylist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.StringWriter;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class Hw05ArrayListCliTest {

    private final Hw05ArrayListCli cli = new Hw05ArrayListCli();

    @Test
    void rootCommandPrintsHelpToStdout() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[0], out, err);

        assertEquals(0, exitCode);
        assertTrue(out.toString().contains("task01"));
        assertEquals("", err.toString());
    }

    @Test
    void task01PrintsSplitLists() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[]{"task01", "--list", "{1,4,7,6,5,2,1,3}", "--pivot", "7"}, out, err);

        assertEquals(0, exitCode);
        assertEquals("{1,4}\n{6,5,2,1,3}\n", out.toString());
        assertEquals("", err.toString());
    }

    @Test
    void task01ReportsMissingPivotToStderr() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[]{"task01", "--list", "1,2,3", "--pivot", "7"}, out, err);

        assertEquals(2, exitCode);
        assertEquals("", out.toString());
        assertEquals(
            "Pivot value '7' was not found in the list. Provide a pivot that exists in the input list.\n",
            err.toString()
        );
    }

    @Test
    void task02PrintsGeneratedFormulaList() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[]{"task02", "4"}, out, err);

        assertEquals(0, exitCode);
        assertEquals("{-2,0,0,-2,-6}\n", out.toString());
        assertEquals("", err.toString());
    }

    @Test
    void task03PrintsPowerList() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[]{"task03", "4"}, out, err);

        assertEquals(0, exitCode);
        assertEquals("{1,2,4,8,16}\n", out.toString());
        assertEquals("", err.toString());
    }

    @Test
    void task04PrintsInjectedList() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[]{"task04", "--list", "{1,3,2,4}", "--value", "2"}, out, err);

        assertEquals(0, exitCode);
        assertEquals("{2,1,2,3,2,2,2,4}\n", out.toString());
        assertEquals("", err.toString());
    }

    @Test
    void task05PrintsAllStudentsWithMatchingName() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();
        Path students = Path.of("samples/students.csv");

        int exitCode = cli.execute(
            new String[]{"task05", "--students", students.toString(), "--name", "Maria Petrova"},
            out,
            err
        );

        assertEquals(0, exitCode);
        assertEquals(
            """
            Student{name='Maria Petrova', age=20, grade=5.75, gender='female'}
            Student{name='Maria Petrova', age=23, grade=4.8, gender='female'}
            """,
            out.toString()
        );
        assertEquals("", err.toString());
    }

    @Test
    void task05PrintsNotFoundMessageForMissingStudent() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();
        Path students = Path.of("samples/students.csv");

        int exitCode = cli.execute(
            new String[]{"task05", "--students", students.toString(), "--name", "Unknown"},
            out,
            err
        );

        assertEquals(0, exitCode);
        assertEquals("No students found with name 'Unknown'.\n", out.toString());
        assertEquals("", err.toString());
    }

    @Test
    void task06PrintsAllBooks() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();
        Path books = Path.of("samples/books.csv");

        int exitCode = cli.execute(new String[]{"task06", "--books", books.toString()}, out, err);

        assertEquals(0, exitCode);
        assertTrue(out.toString().contains("Book{author='George Orwell', title='1984', year=1949}"));
        assertTrue(out.toString().contains("Book{author='Jules Verne', title='Journey to the Center of the Earth', year=1864}"));
        assertEquals("", err.toString());
    }

    @Test
    void task06ReportsMissingBooksFile() {
        StringWriter out = new StringWriter();
        StringWriter err = new StringWriter();

        int exitCode = cli.execute(new String[]{"task06", "--books", "missing.csv"}, out, err);

        assertEquals(2, exitCode);
        assertEquals("", out.toString());
        assertEquals(
            "Books file 'missing.csv' was not found. Provide an existing CSV file.\n",
            err.toString()
        );
    }
}
