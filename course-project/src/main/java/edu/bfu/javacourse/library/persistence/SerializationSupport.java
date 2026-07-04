package edu.bfu.javacourse.library.persistence;

import edu.bfu.javacourse.library.LibraryException;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

final class SerializationSupport {

    private static final ObjectInputFilter FILTER = ObjectInputFilter.Config.createFilter(
        "maxdepth=10;maxrefs=100;maxbytes=1048576;"
            + "edu.bfu.javacourse.library.model.*;java.base/*;!*"
    );

    private SerializationSupport() {
    }

    static void write(Path target, Object value) {
        AtomicFileSupport.ensureDirectory(target.getParent());
        Path temporary = null;
        try {
            temporary = Files.createTempFile(
                target.getParent(),
                target.getFileName().toString() + ".",
                ".tmp"
            );
            try (ObjectOutputStream output = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(temporary))
            )) {
                output.writeObject(value);
            }
            AtomicFileSupport.replace(temporary, target);
            temporary = null;
        } catch (IOException exception) {
            throw AtomicFileSupport.storageFailure("serialize object to", target, exception);
        } finally {
            if (temporary != null) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (IOException ignored) {
                    // The primary write failure remains the actionable error.
                }
            }
        }
    }

    static <T> T read(Path source, Class<T> expectedType) {
        try (ObjectInputStream input = new ObjectInputStream(
            new BufferedInputStream(Files.newInputStream(source))
        )) {
            input.setObjectInputFilter(FILTER);
            Object value = input.readObject();
            if (!expectedType.isInstance(value)) {
                throw new LibraryException(
                    "Invalid serialized file '" + source + "'. Expected "
                        + expectedType.getSimpleName() + " data."
                );
            }
            return expectedType.cast(value);
        } catch (LibraryException exception) {
            throw exception;
        } catch (IOException | ClassNotFoundException exception) {
            throw AtomicFileSupport.storageFailure("read serialized file", source, exception);
        }
    }
}
