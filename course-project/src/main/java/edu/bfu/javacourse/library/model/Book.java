package edu.bfu.javacourse.library.model;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

public final class Book implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String title;
    private final String author;
    private final String content;
    private final String isbn;

    public Book(String title, String author, String content, String isbn) {
        this.title = Objects.requireNonNull(title, "title");
        this.author = Objects.requireNonNull(author, "author");
        this.content = Objects.requireNonNull(content, "content");
        this.isbn = Objects.requireNonNull(isbn, "isbn");
    }

    public String title() {
        return title;
    }

    public String author() {
        return author;
    }

    public String content() {
        return content;
    }

    public String isbn() {
        return isbn;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Book book)) {
            return false;
        }
        return title.equals(book.title)
            && author.equals(book.author)
            && content.equals(book.content)
            && isbn.equals(book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, content, isbn);
    }

    @Override
    public String toString() {
        return "Book[title=" + title + ", author=" + author + ", isbn=" + isbn + "]";
    }
}
