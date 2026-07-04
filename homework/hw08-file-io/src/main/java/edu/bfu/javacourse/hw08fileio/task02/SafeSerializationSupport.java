package edu.bfu.javacourse.hw08fileio.task02;

import edu.bfu.javacourse.hw08fileio.ValidationException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidClassException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Set;

public final class SafeSerializationSupport {

    public <T extends Serializable> void write(Path path, T object) throws IOException {
        if (path == null) {
            throw new ValidationException("Missing output file path. Provide a writable file path.");
        }
        Path normalizedPath = path.toAbsolutePath().normalize();
        Files.createDirectories(normalizedPath.getParent());
        try (OutputStream outputStream = Files.newOutputStream(
            normalizedPath,
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING,
            StandardOpenOption.WRITE
        );
             ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream)) {
            objectOutputStream.writeObject(object);
        }
    }

    public <T> T read(Path path, Class<T> expectedType, Set<Class<?>> allowedTypes) throws IOException {
        if (path == null) {
            throw new ValidationException("Missing input file path. Provide a readable serialized file.");
        }
        if (!Files.exists(path)) {
            throw new ValidationException("Serialized file '" + path + "' was not found. Provide an existing file.");
        }

        try (InputStream inputStream = Files.newInputStream(path);
             ObjectInputStream objectInputStream = new ObjectInputStream(inputStream)) {
            objectInputStream.setObjectInputFilter(createFilter(allowedTypes));
            Object object = objectInputStream.readObject();
            if (!expectedType.isInstance(object)) {
                throw new ValidationException(
                    "Serialized file '" + path + "' does not contain a " + expectedType.getSimpleName() + " object."
                );
            }
            return expectedType.cast(object);
        } catch (InvalidClassException | ClassNotFoundException exception) {
            throw new ValidationException(
                "Serialized file '" + path + "' contains an unreadable or disallowed type. Read only files created by this module.",
                exception
            );
        }
    }

    private ObjectInputFilter createFilter(Set<Class<?>> allowedTypes) {
        return filterInfo -> {
            Class<?> serialClass = filterInfo.serialClass();
            if (serialClass == null) {
                return ObjectInputFilter.Status.UNDECIDED;
            }
            return allowedTypes.contains(serialClass) ? ObjectInputFilter.Status.ALLOWED : ObjectInputFilter.Status.REJECTED;
        };
    }
}
