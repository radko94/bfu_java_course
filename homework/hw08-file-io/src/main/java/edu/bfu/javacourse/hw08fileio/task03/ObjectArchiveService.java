package edu.bfu.javacourse.hw08fileio.task03;

import edu.bfu.javacourse.hw08fileio.task02.SafeSerializationSupport;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedObject;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedPoint;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedStudent;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedTime;
import java.io.IOException;
import java.util.Set;

import java.nio.file.Path;

public final class ObjectArchiveService {

    private final SafeSerializationSupport serializationSupport = new SafeSerializationSupport();

    public void write(Path path, ArchivedObject object) throws IOException {
        serializationSupport.write(path, object);
    }

    public ArchivedObject read(Path path) throws IOException {
        return serializationSupport.read(
            path,
            ArchivedObject.class,
            Set.of(ArchivedStudent.class, ArchivedPoint.class, ArchivedTime.class)
        );
    }
}
