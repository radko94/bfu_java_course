package edu.bfu.javacourse.hw08fileio.task02;

import edu.bfu.javacourse.hw08fileio.ValidationException;
import edu.bfu.javacourse.hw08fileio.task02.model.User;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.regex.Pattern;

public final class SerializedUserStore {

    private static final Pattern NICKNAME_PATTERN = Pattern.compile("[A-Za-z0-9._-]+");

    private final SafeSerializationSupport serializationSupport = new SafeSerializationSupport();

    public void register(Path storeDir, String nickname, String password) throws IOException {
        Path userFile = resolveUserFile(storeDir, nickname);
        validatePassword(password);
        Files.createDirectories(storeDir);
        if (Files.exists(userFile)) {
            throw new ValidationException(
                "User '" + nickname + "' is already registered. Choose a different nickname or log in instead."
            );
        }

        serializationSupport.write(userFile, new User(nickname, password));
    }

    public void login(Path storeDir, String nickname, String password) throws IOException {
        Path userFile = resolveUserFile(storeDir, nickname);
        validatePassword(password);
        User user = serializationSupport.read(userFile, User.class, Set.of(User.class));
        if (!user.password().equals(password)) {
            throw new ValidationException(
                "Incorrect password for user '" + nickname + "'. Re-enter the password and try again."
            );
        }
    }

    private Path resolveUserFile(Path storeDir, String nickname) {
        if (storeDir == null) {
            throw new ValidationException("Missing store directory value. Provide a writable directory path.");
        }
        validateNickname(nickname);
        Path normalizedDirectory = storeDir.toAbsolutePath().normalize();
        return normalizedDirectory.resolve(nickname + ".ser").normalize();
    }

    private void validateNickname(String nickname) {
        if (nickname == null || nickname.isBlank() || !NICKNAME_PATTERN.matcher(nickname).matches()) {
            throw new ValidationException(
                "Invalid nickname value '" + nickname + "'. Use only letters, digits, dot, underscore, or hyphen."
            );
        }
    }

    private void validatePassword(String password) {
        if (password == null || password.isBlank()) {
            throw new ValidationException("Invalid password value. Expected a non-blank password.");
        }
    }
}
