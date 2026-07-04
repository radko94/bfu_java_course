package edu.bfu.javacourse.hw08fileio.task01;

import edu.bfu.javacourse.hw08fileio.ValidationException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.regex.Pattern;

public final class PlaintextCredentialStore {

    private static final Pattern USERNAME_PATTERN = Pattern.compile("[A-Za-z0-9._-]+");

    public void register(Path storeDir, String username, String password) throws IOException {
        Path userFile = resolveUserFile(storeDir, username);
        validatePassword(password);
        Files.createDirectories(storeDir);
        if (Files.exists(userFile)) {
            throw new ValidationException(
                "User '" + username + "' is already registered. Choose a different username or log in instead."
            );
        }

        Files.writeString(userFile, password, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
    }

    public void login(Path storeDir, String username, String password) throws IOException {
        Path userFile = resolveUserFile(storeDir, username);
        validatePassword(password);
        if (!Files.exists(userFile)) {
            throw new ValidationException(
                "User file for '" + username + "' was not found. Register this user before attempting login."
            );
        }

        String storedPassword = Files.readString(userFile, StandardCharsets.UTF_8);
        if (!storedPassword.equals(password)) {
            throw new ValidationException(
                "Incorrect password for user '" + username + "'. Re-enter the password and try again."
            );
        }
    }

    private Path resolveUserFile(Path storeDir, String username) {
        if (storeDir == null) {
            throw new ValidationException("Missing store directory value. Provide a writable directory path.");
        }
        validateUsername(username);
        Path normalizedDirectory = storeDir.toAbsolutePath().normalize();
        return normalizedDirectory.resolve(username).normalize();
    }

    private void validateUsername(String username) {
        if (username == null || username.isBlank() || !USERNAME_PATTERN.matcher(username).matches()) {
            throw new ValidationException(
                "Invalid username value '" + username + "'. Use only letters, digits, dot, underscore, or hyphen."
            );
        }
    }

    private void validatePassword(String password) {
        if (password == null || password.isBlank()) {
            throw new ValidationException("Invalid password value. Expected a non-blank password.");
        }
    }
}
