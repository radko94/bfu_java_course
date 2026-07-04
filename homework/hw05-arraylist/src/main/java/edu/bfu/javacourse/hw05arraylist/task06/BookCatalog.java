package edu.bfu.javacourse.hw05arraylist.task06;

import edu.bfu.javacourse.hw05arraylist.task06.model.Book;
import java.util.ArrayList;
import java.util.List;

public final class BookCatalog {

    public ArrayList<Book> listBooks(List<Book> books) {
        return new ArrayList<>(books);
    }
}
