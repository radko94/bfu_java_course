package edu.bfu.javacourse.library.cli;

import edu.bfu.javacourse.library.LibraryException;
import edu.bfu.javacourse.library.model.Book;
import edu.bfu.javacourse.library.model.User;
import edu.bfu.javacourse.library.service.Administration;
import edu.bfu.javacourse.library.service.RentalResult;
import edu.bfu.javacourse.library.validation.LibraryValidators;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.Arrays;
import java.util.List;

public final class LibraryConsole {

    private final Administration administration;
    private final BufferedReader input;
    private final PrintWriter out;
    private final PrintWriter err;

    public LibraryConsole(
        Administration administration,
        Reader input,
        PrintWriter out,
        PrintWriter err
    ) {
        this.administration = administration;
        this.input = input instanceof BufferedReader buffered
            ? buffered
            : new BufferedReader(input);
        this.out = out;
        this.err = err;
    }

    public int run() {
        try {
            while (true) {
                printMainMenu();
                switch (read("Choose an option:")) {
                    case "1" -> userLogin();
                    case "2" -> administratorLogin();
                    case "3" -> register();
                    case "4" -> {
                        out.println("Goodbye.");
                        out.flush();
                        return 0;
                    }
                    default -> error("Invalid main-menu option. Expected 1, 2, 3, or 4.");
                }
            }
        } catch (EndOfInput exception) {
            out.println("Input closed. Goodbye.");
            out.flush();
            return 0;
        } catch (IOException exception) {
            error("Could not read console input. Restart the application and try again.");
            return 1;
        }
    }

    public int initializeAdministrator(String username) {
        final char[] password;
        try {
            password = readPasswordUnchecked("Administrator password:");
        } catch (EndOfInput exception) {
            error("Administrator password was not provided. Run --init-admin again.");
            return 2;
        } catch (LibraryException exception) {
            error(exception.getMessage());
            return 1;
        }
        try {
            administration.registerAdministrator(username, password);
            out.println("Administrator '" + username + "' created.");
            out.flush();
            return 0;
        } catch (LibraryException exception) {
            error(exception.getMessage());
            return 2;
        } finally {
            Arrays.fill(password, '\0');
        }
    }

    private void printMainMenu() {
        out.println();
        out.println("Virtual Library");
        out.println("1. User login");
        out.println("2. Administrator login");
        out.println("3. Register");
        out.println("4. Exit");
        out.flush();
    }

    private void register() throws IOException {
        String username = read("Username:");
        String email = read("Email:");
        char[] password = readPassword("Password:");
        try {
            administration.registerUser(username, email, password);
            out.println("Registration successful. Please log in.");
            out.flush();
        } catch (LibraryException exception) {
            error(exception.getMessage());
            return;
        } finally {
            Arrays.fill(password, '\0');
        }
        userLogin();
    }

    private void userLogin() throws IOException {
        String username = read("Username:");
        char[] password = readPassword("Password:");
        try {
            User user = administration.authenticateUser(username, password);
            out.println("User login successful.");
            out.flush();
            userMenu(user);
        } catch (LibraryException exception) {
            error(exception.getMessage());
        } finally {
            Arrays.fill(password, '\0');
        }
    }

    private void administratorLogin() throws IOException {
        String username = read("Administrator username:");
        char[] password = readPassword("Administrator password:");
        try {
            administration.authenticateAdministrator(username, password);
            out.println("Administrator login successful.");
            out.flush();
            administratorMenu();
        } catch (LibraryException exception) {
            error(exception.getMessage());
        } finally {
            Arrays.fill(password, '\0');
        }
    }

    private void userMenu(User user) throws IOException {
        while (true) {
            out.println();
            out.println("User Menu");
            out.println("1. Deposit money");
            out.println("2. Search for a book");
            out.println("3. Log out");
            out.flush();

            switch (read("Choose an option:")) {
                case "1" -> deposit(user);
                case "2" -> search(user);
                case "3" -> {
                    out.println("User logged out.");
                    out.flush();
                    return;
                }
                default -> error("Invalid user-menu option. Expected 1, 2, or 3.");
            }
        }
    }

    private void deposit(User user) throws IOException {
        String amount = read("Deposit amount:");
        try {
            java.math.BigDecimal balance = administration.deposit(user.id(), amount);
            out.println("Current deposit: " + balance.toPlainString());
            out.flush();
        } catch (LibraryException exception) {
            error(exception.getMessage());
        }
    }

    private void search(User user) throws IOException {
        while (true) {
            String title = read("Book title:");
            final List<Book> matches;
            try {
                matches = administration.searchBooks(title);
            } catch (LibraryException exception) {
                error(exception.getMessage());
                return;
            }

            if (matches.isEmpty()) {
                out.println("No books found with title '" + title.trim() + "'.");
                out.flush();
                return;
            }

            matches.forEach(book -> out.println(book));
            out.flush();
            Book selected = selectBook(matches);

            while (true) {
                out.println("1. Rent");
                out.println("2. New search");
                out.println("3. Exit search");
                out.flush();
                switch (read("Choose an option:")) {
                    case "1" -> {
                        rent(user, selected);
                        return;
                    }
                    case "2" -> {
                        break;
                    }
                    case "3" -> {
                        return;
                    }
                    default -> {
                        error("Invalid search-menu option. Expected 1, 2, or 3.");
                        continue;
                    }
                }
                break;
            }
        }
    }

    private Book selectBook(List<Book> matches) throws IOException {
        if (matches.size() == 1) {
            return matches.getFirst();
        }

        while (true) {
            String isbn = read("Multiple books matched. Enter the ISBN to select:");
            final String normalizedIsbn;
            try {
                normalizedIsbn = LibraryValidators.isbn(isbn);
            } catch (LibraryException exception) {
                error(exception.getMessage());
                continue;
            }
            for (Book book : matches) {
                if (book.isbn().equals(normalizedIsbn)) {
                    return book;
                }
            }
            error("Selected ISBN '" + isbn + "' is not among the search results.");
        }
    }

    private void rent(User user, Book selected) {
        try {
            RentalResult rental = administration.rentBook(user.id(), selected.isbn());
            out.println("Rental successful. Remaining deposit: "
                + rental.remainingDeposit().toPlainString());
            out.println("Content:");
            out.println(rental.book().content());
            out.flush();
        } catch (LibraryException exception) {
            error(exception.getMessage());
        }
    }

    private void administratorMenu() throws IOException {
        while (true) {
            out.println();
            out.println("Administrator Menu");
            out.println("1. Add book");
            out.println("2. Delete book");
            out.println("3. Log out");
            out.flush();
            switch (read("Choose an option:")) {
                case "1" -> addBook();
                case "2" -> deleteBook();
                case "3" -> {
                    out.println("Administrator logged out.");
                    out.flush();
                    return;
                }
                default -> error("Invalid administrator-menu option. Expected 1, 2, or 3.");
            }
        }
    }

    private void addBook() throws IOException {
        String title = read("Title:");
        String author = read("Author:");
        String content = read("Content:");
        String isbn = read("ISBN:");
        try {
            Book book = administration.addBook(title, author, content, isbn);
            out.println("Book added: " + book);
            out.flush();
        } catch (LibraryException exception) {
            error(exception.getMessage());
        }
    }

    private void deleteBook() throws IOException {
        String isbn = read("ISBN:");
        try {
            administration.deleteBook(isbn);
            out.println("Book deleted.");
            out.flush();
        } catch (LibraryException exception) {
            error(exception.getMessage());
        }
    }

    private String read(String prompt) throws IOException {
        out.println(prompt);
        out.flush();
        String value = input.readLine();
        if (value == null) {
            throw new EndOfInput();
        }
        return value;
    }

    private char[] readPassword(String prompt) throws IOException {
        return read(prompt).toCharArray();
    }

    private char[] readPasswordUnchecked(String prompt) {
        try {
            return readPassword(prompt);
        } catch (EndOfInput exception) {
            throw exception;
        } catch (IOException exception) {
            throw new LibraryException(
                "Could not read console input. Restart the application and try again.",
                exception
            );
        }
    }

    private void error(String message) {
        err.println(message);
        err.flush();
    }

    private static final class EndOfInput extends RuntimeException {
    }
}
