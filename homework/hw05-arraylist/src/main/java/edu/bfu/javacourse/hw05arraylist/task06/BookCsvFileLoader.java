package edu.bfu.javacourse.hw05arraylist.task06;

import edu.bfu.javacourse.hw05arraylist.ValidationException;
import edu.bfu.javacourse.hw05arraylist.task06.model.Book;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class BookCsvFileLoader {

    private static final int EXPECTED_BOOK_COUNT = 10;

    public List<Book> load(Path path) throws IOException {
        if (path == null) {
            throw new ValidationException("Missing books file path. Provide a readable CSV file path.");
        }
        if (!Files.exists(path)) {
            throw new ValidationException("Books file '" + path + "' was not found. Provide an existing CSV file.");
        }

        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        if (lines.size() != EXPECTED_BOOK_COUNT) {
            throw new ValidationException(
                "Invalid book count '" + lines.size() + "' in '" + path + "'. Expected exactly 10 books."
            );
        }

        ArrayList<Book> books = new ArrayList<>(EXPECTED_BOOK_COUNT);
        for (int index = 0; index < lines.size(); index++) {
            books.add(parseLine(lines.get(index), index + 1));
        }
        return books;
    }

    private Book parseLine(String line, int lineNumber) {
        String[] parts = line.split(";", -1);
        if (parts.length != 3) {
            throw new ValidationException(
                "Invalid book record on line " + lineNumber + ". Expected format 'author;title;year'."
            );
        }

        String author = parts[0].trim();
        String title = parts[1].trim();
        String yearToken = parts[2].trim();
        try {
            return new Book(author, title, Integer.parseInt(yearToken));
        } catch (NumberFormatException exception) {
            throw new ValidationException(
                "Invalid year value on book line " + lineNumber + ". Expected a whole number year.",
                exception
            );
        }
    }
}
