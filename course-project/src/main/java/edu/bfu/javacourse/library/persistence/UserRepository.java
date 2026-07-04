package edu.bfu.javacourse.library.persistence;

import edu.bfu.javacourse.library.LibraryException;
import edu.bfu.javacourse.library.model.User;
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
import java.util.UUID;

public final class UserRepository {

    private final Path usersDirectory;
    private final Path indexFile;

    public UserRepository(Path dataDirectory) {
        this.usersDirectory = dataDirectory.resolve("users");
        this.indexFile = dataDirectory.resolve("users.txt");
    }

    public void initialize() {
        AtomicFileSupport.ensureDirectory(usersDirectory);
        AtomicFileSupport.ensureTextFile(indexFile);
    }

    public void add(User user) {
        List<UserIndexEntry> entries = loadEntries();
        String normalizedUsername = LibraryValidators.normalizeKey(user.username());
        boolean duplicate = entries.stream()
            .anyMatch(entry -> LibraryValidators.normalizeKey(entry.username()).equals(normalizedUsername));
        if (duplicate) {
            throw new LibraryException(
                "Username '" + user.username() + "' is already registered. Choose another username."
            );
        }

        Path userFile = userFile(user.id());
        if (Files.exists(userFile)) {
            throw new LibraryException(
                "User identifier '" + user.id() + "' already exists. Retry registration."
            );
        }

        SerializationSupport.write(userFile, user);
        entries.add(new UserIndexEntry(user.id(), user.username()));
        try {
            writeEntries(entries);
        } catch (LibraryException exception) {
            try {
                Files.deleteIfExists(userFile);
            } catch (IOException cleanupFailure) {
                exception.addSuppressed(cleanupFailure);
            }
            throw exception;
        }
    }

    public Optional<User> findByUsername(String username) {
        Map<String, UUID> index = new HashMap<>();
        for (UserIndexEntry entry : loadEntries()) {
            index.put(LibraryValidators.normalizeKey(entry.username()), entry.id());
        }
        UUID id = index.get(LibraryValidators.normalizeKey(username));
        return id == null ? Optional.empty() : findById(id);
    }

    public Optional<User> findById(UUID id) {
        Path file = userFile(id);
        if (!Files.exists(file)) {
            return Optional.empty();
        }
        User user = SerializationSupport.read(file, User.class);
        if (!id.equals(user.id())) {
            throw new LibraryException(
                "Invalid serialized user file '" + file + "'. The stored identifier does not match its filename."
            );
        }
        return Optional.of(user);
    }

    public void save(User user) {
        Path file = userFile(user.id());
        if (!Files.exists(file)) {
            throw new LibraryException(
                "User '" + user.id() + "' was not found. Register the user before updating it."
            );
        }
        SerializationSupport.write(file, user);
    }

    private Path userFile(UUID id) {
        return usersDirectory.resolve(id + ".ser");
    }

    private List<UserIndexEntry> loadEntries() {
        List<UserIndexEntry> entries = new ArrayList<>();
        Set<UUID> identifiers = new HashSet<>();
        Set<String> usernames = new HashSet<>();
        int lineNumber = 0;
        for (String line : AtomicFileSupport.readLines(indexFile)) {
            lineNumber++;
            if (line.isBlank()) {
                continue;
            }

            int separator = line.indexOf(',');
            if (separator <= 0 || separator == line.length() - 1) {
                throw invalidIndex(lineNumber, line);
            }
            try {
                UUID id = UUID.fromString(line.substring(0, separator).trim());
                String username = LibraryValidators.username(line.substring(separator + 1));
                String normalizedUsername = LibraryValidators.normalizeKey(username);
                if (!identifiers.add(id) || !usernames.add(normalizedUsername)) {
                    throw invalidIndex(lineNumber, line);
                }
                entries.add(new UserIndexEntry(id, username));
            } catch (IllegalArgumentException exception) {
                throw invalidIndex(lineNumber, line);
            }
        }
        return entries;
    }

    private void writeEntries(List<UserIndexEntry> entries) {
        List<String> lines = entries.stream()
            .map(entry -> entry.id() + "," + entry.username())
            .toList();
        AtomicFileSupport.writeLines(indexFile, lines);
    }

    private LibraryException invalidIndex(int lineNumber, String line) {
        return new LibraryException(
            "Invalid user index entry at '" + indexFile + "' line " + lineNumber
                + ": '" + line + "'. Expected unique uuid,username values."
        );
    }

    private record UserIndexEntry(UUID id, String username) {
    }
}
