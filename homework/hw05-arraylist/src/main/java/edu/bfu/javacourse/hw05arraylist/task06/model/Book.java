package edu.bfu.javacourse.hw05arraylist.task06.model;

import edu.bfu.javacourse.hw05arraylist.ValidationException;

public record Book(String author, String title, int year) {

    public Book {
        if (author == null || author.isBlank()) {
            throw new ValidationException("Invalid book author value. Expected a non-blank author.");
        }
        if (title == null || title.isBlank()) {
            throw new ValidationException("Invalid book title value. Expected a non-blank title.");
        }
        if (year <= 0) {
            throw new ValidationException("Invalid book year value '" + year + "'. Expected a positive integer.");
        }
    }

    public String printInfo() {
        return "Book{author='%s', title='%s', year=%d}".formatted(author, title, year);
    }
}
