package edu.bfu.javacourse.library.persistence;

import edu.bfu.javacourse.library.LibraryException;
import edu.bfu.javacourse.library.model.Book;
import edu.bfu.javacourse.library.validation.LibraryValidators;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class BookRepository {

    private final Path booksDirectory;
    private final Path catalogueFile;

    public BookRepository(Path dataDirectory) {
        this.booksDirectory = dataDirectory.resolve("books");
        this.catalogueFile = dataDirectory.resolve("catalogue.txt");
    }

    public void initialize() {
        AtomicFileSupport.ensureDirectory(booksDirectory);
        AtomicFileSupport.ensureTextFile(catalogueFile);
    }

    public void add(Book book) {
        List<CatalogueEntry> entries = loadEntries();
        boolean duplicate = entries.stream().anyMatch(entry -> entry.isbn().equals(book.isbn()));
        if (duplicate || Files.exists(bookFile(book.isbn()))) {
            throw new LibraryException(
                "ISBN '" + book.isbn() + "' is already registered. Use a unique ISBN."
            );
        }

        Path bookFile = bookFile(book.isbn());
        SerializationSupport.write(bookFile, book);
        entries.add(new CatalogueEntry(book.title(), book.isbn()));
        try {
            writeEntries(entries);
        } catch (LibraryException exception) {
            try {
                Files.deleteIfExists(bookFile);
            } catch (IOException cleanupFailure) {
                exception.addSuppressed(cleanupFailure);
            }
            throw exception;
        }
    }

    public List<Book> findByTitle(String title) {
        Map<String, List<CatalogueEntry>> titleIndex = new HashMap<>();
        for (CatalogueEntry entry : loadEntries()) {
            titleIndex.computeIfAbsent(
                LibraryValidators.normalizeKey(entry.title()),
                ignored -> new ArrayList<>()
            ).add(entry);
        }

        List<CatalogueEntry> matches = titleIndex.getOrDefault(
            LibraryValidators.normalizeKey(title),
            List.of()
        );
        List<Book> books = new ArrayList<>();
        for (CatalogueEntry match : matches) {
            books.add(readAndVerify(match));
        }
        return List.copyOf(books);
    }

    public Optional<Book> findByIsbn(String isbn) {
        Path file = bookFile(isbn);
        if (!Files.exists(file)) {
            return Optional.empty();
        }
        Book book = SerializationSupport.read(file, Book.class);
        if (!isbn.equals(book.isbn())) {
            throw new LibraryException(
                "Invalid serialized book file '" + file + "'. The stored ISBN does not match its filename."
            );
        }
        return Optional.of(book);
    }

    public void delete(String isbn) {
        List<CatalogueEntry> entries = loadEntries();
        boolean removed = entries.removeIf(entry -> entry.isbn().equals(isbn));
        if (!removed) {
            throw new LibraryException(
                "Book ISBN '" + isbn + "' was not found. Enter an ISBN from the catalogue."
            );
        }

        writeEntries(entries);
        try {
            Files.deleteIfExists(bookFile(isbn));
        } catch (IOException exception) {
            throw AtomicFileSupport.storageFailure("delete book file", bookFile(isbn), exception);
        }
    }

    private Book readAndVerify(CatalogueEntry entry) {
        Book book = findByIsbn(entry.isbn()).orElseThrow(() -> new LibraryException(
            "Catalogue entry for ISBN '" + entry.isbn()
                + "' has no book file. Restore the file or delete the stale catalogue entry."
        ));
        if (!entry.title().equals(book.title())) {
            throw new LibraryException(
                "Catalogue title for ISBN '" + entry.isbn()
                    + "' does not match the serialized book. Repair the catalogue entry."
            );
        }
        return book;
    }

    private Path bookFile(String isbn) {
        return booksDirectory.resolve(isbn + ".ser");
    }

    private List<CatalogueEntry> loadEntries() {
        List<CatalogueEntry> entries = new ArrayList<>();
        Set<String> isbns = new HashSet<>();
        int lineNumber = 0;
        for (String line : AtomicFileSupport.readLines(catalogueFile)) {
            lineNumber++;
            if (line.isBlank()) {
                continue;
            }

            int separator = line.lastIndexOf(',');
            if (separator <= 0 || separator == line.length() - 1) {
                throw invalidCatalogue(lineNumber, line);
            }
            try {
                String title = LibraryValidators.title(line.substring(0, separator));
                String isbn = LibraryValidators.isbn(line.substring(separator + 1));
                if (!isbns.add(isbn)) {
                    throw invalidCatalogue(lineNumber, line);
                }
                entries.add(new CatalogueEntry(title, isbn));
            } catch (LibraryException exception) {
                throw invalidCatalogue(lineNumber, line);
            }
        }
        return entries;
    }

    private void writeEntries(List<CatalogueEntry> entries) {
        List<String> lines = entries.stream()
            .map(entry -> entry.title() + "," + entry.isbn())
            .toList();
        AtomicFileSupport.writeLines(catalogueFile, lines);
    }

    private LibraryException invalidCatalogue(int lineNumber, String line) {
        return new LibraryException(
            "Invalid catalogue entry at '" + catalogueFile + "' line " + lineNumber
                + ": '" + line + "'. Expected unique title,isbn values with a valid ISBN."
        );
    }

    private record CatalogueEntry(String title, String isbn) {
    }
}
