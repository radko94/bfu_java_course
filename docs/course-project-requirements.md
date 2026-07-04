# Course Project Requirements

## Source

Canonical document:
`.resources/course-project/javaprojectlibrary(1).docx`

Bulgarian title: `Задача за проектиране на виртуална библиотека`
(`Virtual Library Design Task`).

If this document conflicts with the source `.docx`, the `.docx` wins.

## Functional Requirements

### 1. Main Menu

Provide four actions:

1. user login
2. administrator login
3. new-user registration
4. exit

### 2. User Registration

Collect username, email, and password. Validate the password, generate a unique
identifier and registration date, and initialize the deposit to zero.

Persist:

- the `User` object in `users/<unique-id>.ser`
- `<unique-id>,<username>` on a new line in the registered-user index

After successful registration, open the user-login flow.

### 3. Login

Both login flows collect username and password.

- Administrator credentials come from a manually prepared `admins.txt`.
- User login resolves the unique ID through the user index, reads the user's
  serialized file, and verifies the password.

After successful user login, provide deposit, book-search, and exit actions.

### 4. Administrator Book Management

After administrator login, support adding and deleting books.

Adding a book collects title, author, content, and ISBN, stores these fields in
a `Book`, serializes it to `books/<isbn>.ser`, and adds `title,isbn` to
`catalogue.txt`.

Deleting a book collects its ISBN and removes both the serialized file and its
catalogue entry.

### 5. Deposits

Collect an amount, add it to the current user's deposit, print the current
balance, and persist the updated user.

### 6. Search And Rental

Search `catalogue.txt` by title. For each match, read and print book information
from its serialized file. Then offer:

1. rent
2. new search
3. exit

Renting subtracts `2` from the user's deposit. If the balance is insufficient,
print `недостатъчна наличност` (`insufficient balance`). After a successful
rental, print the book content.

The source recommends implementing the listed operations as methods in an
`Administration` class.

## Recorded Interpretations

- The application is a console application because no GUI technology or visual
  requirements are specified.
- `Administration` is a service facade; repositories remain responsible for
  low-level persistence.
- User and administrator passwords are stored as salted hashes rather than
  plaintext.
- Title search is normalized, case-insensitive exact matching.
- Duplicate titles are allowed; duplicate ISBNs and usernames are rejected.
- UUID supplies the unique user identifier.
- `LocalDate` supplies the registration date.
- `BigDecimal` stores deposits and the fixed `2.00` rental price.
- Administrator logout is added as necessary menu navigation.

## Ambiguities To Preserve In Documentation

The source does not specify:

- the registered-user index filename
- administrator-file field encoding
- password policy
- username and email uniqueness rules
- ISBN validation rules
- title-search case sensitivity or partial matching
- currency
- behavior for duplicate titles, missing files, or corrupt serialized data
- concurrency or multi-process locking

The implementation choices above are deliberately small, deterministic, and
appropriate for an oral exam. Multi-process concurrency is out of scope.
