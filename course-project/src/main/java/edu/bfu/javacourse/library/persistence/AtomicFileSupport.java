package edu.bfu.javacourse.library.persistence;

import edu.bfu.javacourse.library.LibraryException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.List;

final class AtomicFileSupport {

    private AtomicFileSupport() {
    }

    static void ensureDirectory(Path directory) {
        try {
            Files.createDirectories(directory);
        } catch (IOException exception) {
            throw storageFailure("create directory", directory, exception);
        }
    }

    static void ensureTextFile(Path file) {
        ensureDirectory(file.getParent());
        if (Files.exists(file)) {
            return;
        }
        try {
            Files.writeString(file, "", StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
        } catch (java.nio.file.FileAlreadyExistsException ignored) {
            // Another initializer created the same file.
        } catch (IOException exception) {
            throw storageFailure("create file", file, exception);
        }
    }

    static List<String> readLines(Path file) {
        try {
            return Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw storageFailure("read file", file, exception);
        }
    }

    static void writeLines(Path target, List<String> lines) {
        ensureDirectory(target.getParent());
        Path temporary = null;
        try {
            temporary = Files.createTempFile(
                target.getParent(),
                target.getFileName().toString() + ".",
                ".tmp"
            );
            Files.write(
                temporary,
                lines,
                StandardCharsets.UTF_8,
                StandardOpenOption.TRUNCATE_EXISTING
            );
            replace(temporary, target);
            temporary = null;
        } catch (IOException exception) {
            throw storageFailure("write file", target, exception);
        } finally {
            deleteTemporary(temporary);
        }
    }

    static void replace(Path temporary, Path target) throws IOException {
        try {
            Files.move(
                temporary,
                target,
                StandardCopyOption.ATOMIC_MOVE,
                StandardCopyOption.REPLACE_EXISTING
            );
        } catch (AtomicMoveNotSupportedException exception) {
            Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    static LibraryException storageFailure(String action, Path path, Exception cause) {
        return new LibraryException(
            "Could not " + action + " '" + path + "'. Check the path and file permissions.",
            cause
        );
    }

    private static void deleteTemporary(Path temporary) {
        if (temporary == null) {
            return;
        }
        try {
            Files.deleteIfExists(temporary);
        } catch (IOException ignored) {
            // The primary operation has already failed; the temporary path is harmless.
        }
    }
}
