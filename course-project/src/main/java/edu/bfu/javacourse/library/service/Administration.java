package edu.bfu.javacourse.library.service;

import edu.bfu.javacourse.library.LibraryException;
import edu.bfu.javacourse.library.model.Book;
import edu.bfu.javacourse.library.model.User;
import edu.bfu.javacourse.library.persistence.AdminRepository;
import edu.bfu.javacourse.library.persistence.BookRepository;
import edu.bfu.javacourse.library.persistence.UserRepository;
import edu.bfu.javacourse.library.security.PasswordHasher;
import edu.bfu.javacourse.library.validation.LibraryValidators;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

/**
 * Application facade requested by the assignment.
 */
public final class Administration {

    public static final BigDecimal RENTAL_PRICE = new BigDecimal("2.00");

    private final UserRepository users;
    private final BookRepository books;
    private final AdminRepository admins;
    private final PasswordHasher passwordHasher;
    private final Clock clock;
    private final Supplier<UUID> identifierSupplier;

    public Administration(java.nio.file.Path dataDirectory) {
        this(
            new UserRepository(dataDirectory),
            new BookRepository(dataDirectory),
            new AdminRepository(dataDirectory),
            new PasswordHasher(),
            Clock.systemDefaultZone(),
            UUID::randomUUID
        );
    }

    public Administration(
        UserRepository users,
        BookRepository books,
        AdminRepository admins,
        PasswordHasher passwordHasher,
        Clock clock,
        Supplier<UUID> identifierSupplier
    ) {
        this.users = Objects.requireNonNull(users, "users");
        this.books = Objects.requireNonNull(books, "books");
        this.admins = Objects.requireNonNull(admins, "admins");
        this.passwordHasher = Objects.requireNonNull(passwordHasher, "passwordHasher");
        this.clock = Objects.requireNonNull(clock, "clock");
        this.identifierSupplier = Objects.requireNonNull(identifierSupplier, "identifierSupplier");
    }

    public void initialize() {
        users.initialize();
        books.initialize();
        admins.initialize();
    }

    public User registerUser(String username, String email, char[] password) {
        String validUsername = LibraryValidators.username(username);
        String validEmail = LibraryValidators.email(email);
        LibraryValidators.password(password);

        User user = new User(
            identifierSupplier.get(),
            validUsername,
            validEmail,
            passwordHasher.hash(password),
            LocalDate.now(clock),
            BigDecimal.ZERO.setScale(2)
        );
        users.add(user);
        return user;
    }

    public User authenticateUser(String username, char[] password) {
        User user = users.findByUsername(username).orElseThrow(Administration::loginFailure);
        if (password == null || !passwordHasher.matches(password, user.passwordHash())) {
            throw loginFailure();
        }
        return user;
    }

    public void registerAdministrator(String username, char[] password) {
        String validUsername = LibraryValidators.username(username);
        LibraryValidators.password(password);
        admins.add(validUsername, passwordHasher.hash(password));
    }

    public void authenticateAdministrator(String username, char[] password) {
        String hash = admins.findPasswordHash(username).orElseThrow(Administration::loginFailure);
        if (password == null || !passwordHasher.matches(password, hash)) {
            throw loginFailure();
        }
    }

    public BigDecimal deposit(UUID userId, String rawAmount) {
        BigDecimal amount = LibraryValidators.positiveAmount(rawAmount);
        User user = requireUser(userId);
        BigDecimal updatedDeposit = user.deposit().add(amount).setScale(2);
        users.save(user.withDeposit(updatedDeposit));
        return updatedDeposit;
    }

    public Book addBook(String title, String author, String content, String isbn) {
        Book book = new Book(
            LibraryValidators.title(title),
            LibraryValidators.author(author),
            LibraryValidators.content(content),
            LibraryValidators.isbn(isbn)
        );
        books.add(book);
        return book;
    }

    public void deleteBook(String isbn) {
        books.delete(LibraryValidators.isbn(isbn));
    }

    public List<Book> searchBooks(String title) {
        return books.findByTitle(LibraryValidators.title(title));
    }

    public RentalResult rentBook(UUID userId, String isbn) {
        User user = requireUser(userId);
        String validIsbn = LibraryValidators.isbn(isbn);
        Book book = books.findByIsbn(validIsbn).orElseThrow(() -> new LibraryException(
            "Book ISBN '" + validIsbn + "' was not found. Start a new catalogue search."
        ));

        if (user.deposit().compareTo(RENTAL_PRICE) < 0) {
            throw new LibraryException(
                "Insufficient balance (недостатъчна наличност). Deposit at least "
                    + RENTAL_PRICE.subtract(user.deposit()).toPlainString()
                    + " more before renting."
            );
        }

        BigDecimal remaining = user.deposit().subtract(RENTAL_PRICE).setScale(2);
        users.save(user.withDeposit(remaining));
        return new RentalResult(book, remaining);
    }

    private User requireUser(UUID userId) {
        return users.findById(userId).orElseThrow(() -> new LibraryException(
            "User '" + userId + "' was not found. Log in again or register the account."
        ));
    }

    private static LibraryException loginFailure() {
        return new LibraryException(
            "Invalid username or password. Check both values and try again."
        );
    }
}
