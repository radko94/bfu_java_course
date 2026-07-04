package edu.bfu.javacourse.library.persistence;

import edu.bfu.javacourse.library.LibraryException;
import edu.bfu.javacourse.library.validation.LibraryValidators;
import java.nio.file.Path;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class AdminRepository {

    private final Path adminsFile;

    public AdminRepository(Path dataDirectory) {
        this.adminsFile = dataDirectory.resolve("admins.txt");
    }

    public void initialize() {
        AtomicFileSupport.ensureTextFile(adminsFile);
    }

    public void add(String username, String passwordHash) {
        Map<String, AdminEntry> entries = loadEntries();
        String key = LibraryValidators.normalizeKey(username);
        if (entries.containsKey(key)) {
            throw new LibraryException(
                "Administrator '" + username + "' already exists. Choose another username."
            );
        }
        entries.put(key, new AdminEntry(username, passwordHash));
        List<String> lines = entries.values().stream()
            .map(entry -> entry.username() + "," + entry.passwordHash())
            .toList();
        AtomicFileSupport.writeLines(adminsFile, lines);
    }

    public Optional<String> findPasswordHash(String username) {
        AdminEntry entry = loadEntries().get(LibraryValidators.normalizeKey(username));
        return entry == null ? Optional.empty() : Optional.of(entry.passwordHash());
    }

    private Map<String, AdminEntry> loadEntries() {
        Map<String, AdminEntry> entries = new LinkedHashMap<>();
        int lineNumber = 0;
        for (String line : AtomicFileSupport.readLines(adminsFile)) {
            lineNumber++;
            if (line.isBlank()) {
                continue;
            }
            int separator = line.indexOf(',');
            if (separator <= 0 || separator == line.length() - 1) {
                throw invalidAdmins(lineNumber, line);
            }
            try {
                String username = LibraryValidators.username(line.substring(0, separator));
                String passwordHash = line.substring(separator + 1).trim();
                String key = LibraryValidators.normalizeKey(username);
                if (passwordHash.isEmpty() || entries.putIfAbsent(
                    key,
                    new AdminEntry(username, passwordHash)
                ) != null) {
                    throw invalidAdmins(lineNumber, line);
                }
            } catch (LibraryException exception) {
                throw invalidAdmins(lineNumber, line);
            }
        }
        return entries;
    }

    private LibraryException invalidAdmins(int lineNumber, String line) {
        return new LibraryException(
            "Invalid administrator entry at '" + adminsFile + "' line " + lineNumber
                + ": '" + line + "'. Expected unique username,password-hash values."
        );
    }

    private record AdminEntry(String username, String passwordHash) {
    }
}
