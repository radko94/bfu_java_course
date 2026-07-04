package edu.bfu.javacourse.hw08fileio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.bfu.javacourse.hw08fileio.task01.PlaintextCredentialStore;
import edu.bfu.javacourse.hw08fileio.task02.SafeSerializationSupport;
import edu.bfu.javacourse.hw08fileio.task02.SerializedUserStore;
import edu.bfu.javacourse.hw08fileio.task02.model.User;
import edu.bfu.javacourse.hw08fileio.task03.ObjectArchiveService;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedObject;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedPoint;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedStudent;
import edu.bfu.javacourse.hw08fileio.task03.model.ArchivedTime;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Date;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Hw08FileIoServicesTest {

    private final PlaintextCredentialStore plaintextStore = new PlaintextCredentialStore();
    private final SerializedUserStore serializedUserStore = new SerializedUserStore();
    private final ObjectArchiveService archiveService = new ObjectArchiveService();
    private final SafeSerializationSupport serializationSupport = new SafeSerializationSupport();

    @Test
    void task01RegistersAndLogsInPlaintextUser(@TempDir Path tempDir) throws Exception {
        plaintextStore.register(tempDir, "maria", "secret");
        plaintextStore.login(tempDir, "maria", "secret");

        assertEquals("secret", Files.readString(tempDir.resolve("maria"), StandardCharsets.UTF_8));
    }

    @Test
    void task01RejectsInvalidUsername(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> plaintextStore.register(tempDir, "../bad", "secret")
        );
        assertEquals(
            "Invalid username value '../bad'. Use only letters, digits, dot, underscore, or hyphen.",
            exception.getMessage()
        );
    }

    @Test
    void task01RejectsNullUsername(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> plaintextStore.register(tempDir, null, "secret")
        );
        assertEquals(
            "Invalid username value 'null'. Use only letters, digits, dot, underscore, or hyphen.",
            exception.getMessage()
        );
    }

    @Test
    void task01RejectsWrongPassword(@TempDir Path tempDir) throws Exception {
        plaintextStore.register(tempDir, "maria", "secret");

        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> plaintextStore.login(tempDir, "maria", "wrong")
        );
        assertEquals(
            "Incorrect password for user 'maria'. Re-enter the password and try again.",
            exception.getMessage()
        );
    }

    @Test
    void task01RejectsDuplicateRegistration(@TempDir Path tempDir) throws Exception {
        plaintextStore.register(tempDir, "maria", "secret");

        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> plaintextStore.register(tempDir, "maria", "other")
        );
        assertEquals(
            "User 'maria' is already registered. Choose a different username or log in instead.",
            exception.getMessage()
        );
    }

    @Test
    void task01RejectsBlankPassword(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> plaintextStore.register(tempDir, "maria", " ")
        );
        assertEquals("Invalid password value. Expected a non-blank password.", exception.getMessage());
    }

    @Test
    void task01RejectsNullPassword(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> plaintextStore.register(tempDir, "maria", null)
        );
        assertEquals("Invalid password value. Expected a non-blank password.", exception.getMessage());
    }

    @Test
    void task01RejectsBlankUsername(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> plaintextStore.register(tempDir, " ", "secret")
        );
        assertEquals(
            "Invalid username value ' '. Use only letters, digits, dot, underscore, or hyphen.",
            exception.getMessage()
        );
    }

    @Test
    void task01RejectsMissingStoreDirectory() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> plaintextStore.register(null, "maria", "secret")
        );
        assertEquals("Missing store directory value. Provide a writable directory path.", exception.getMessage());
    }

    @Test
    void task02RegistersAndLogsInSerializedUser(@TempDir Path tempDir) throws Exception {
        serializedUserStore.register(tempDir, "ivan", "pass123");
        serializedUserStore.login(tempDir, "ivan", "pass123");

        assertTrue(Files.exists(tempDir.resolve("ivan.ser")));
    }

    @Test
    void task02RejectsDuplicateNickname(@TempDir Path tempDir) throws Exception {
        serializedUserStore.register(tempDir, "ivan", "pass123");

        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializedUserStore.register(tempDir, "ivan", "other")
        );
        assertEquals(
            "User 'ivan' is already registered. Choose a different nickname or log in instead.",
            exception.getMessage()
        );
    }

    @Test
    void task02RejectsInvalidNickname(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializedUserStore.register(tempDir, "bad/name", "pass123")
        );
        assertEquals(
            "Invalid nickname value 'bad/name'. Use only letters, digits, dot, underscore, or hyphen.",
            exception.getMessage()
        );
    }

    @Test
    void task02RejectsNullNickname(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializedUserStore.register(tempDir, null, "pass123")
        );
        assertEquals(
            "Invalid nickname value 'null'. Use only letters, digits, dot, underscore, or hyphen.",
            exception.getMessage()
        );
    }

    @Test
    void task02RejectsWrongPassword(@TempDir Path tempDir) throws Exception {
        serializedUserStore.register(tempDir, "ivan", "pass123");

        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializedUserStore.login(tempDir, "ivan", "wrong")
        );
        assertEquals(
            "Incorrect password for user 'ivan'. Re-enter the password and try again.",
            exception.getMessage()
        );
    }

    @Test
    void task02RejectsBlankPassword(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializedUserStore.register(tempDir, "ivan", " ")
        );
        assertEquals("Invalid password value. Expected a non-blank password.", exception.getMessage());
    }

    @Test
    void task02RejectsNullPassword(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializedUserStore.register(tempDir, "ivan", null)
        );
        assertEquals("Invalid password value. Expected a non-blank password.", exception.getMessage());
    }

    @Test
    void task02RejectsBlankNickname(@TempDir Path tempDir) {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializedUserStore.register(tempDir, " ", "pass123")
        );
        assertEquals(
            "Invalid nickname value ' '. Use only letters, digits, dot, underscore, or hyphen.",
            exception.getMessage()
        );
    }

    @Test
    void task02RejectsMissingStoreDirectory() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializedUserStore.register(null, "ivan", "pass123")
        );
        assertEquals("Missing store directory value. Provide a writable directory path.", exception.getMessage());
    }

    @Test
    void task02RejectsDisallowedSerializedType(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("bad.ser");
        try (ObjectOutputStream outputStream = new ObjectOutputStream(Files.newOutputStream(file))) {
            outputStream.writeObject(new Date());
        }

        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializationSupport.read(file, User.class, Set.of(User.class))
        );
        assertEquals(
            "Serialized file '" + file + "' contains an unreadable or disallowed type. Read only files created by this module.",
            exception.getMessage()
        );
    }

    @Test
    void task02RejectsWrongExpectedType(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("user.ser");
        serializationSupport.write(file, new User("ivan", "pass123"));

        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializationSupport.read(file, ArchivedObject.class, Set.of(User.class))
        );
        assertEquals(
            "Serialized file '" + file + "' does not contain a ArchivedObject object.",
            exception.getMessage()
        );
    }

    @Test
    void task02RejectsStringWhenDifferentTypeIsExpected(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("string.ser");
        serializationSupport.write(file, "plain-text");

        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializationSupport.read(file, User.class, Set.of(User.class))
        );
        assertEquals(
            "Serialized file '" + file + "' does not contain a User object.",
            exception.getMessage()
        );
    }

    @Test
    void task02RejectsMissingOutputPath() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializationSupport.write(null, new User("ivan", "pass123"))
        );
        assertEquals("Missing output file path. Provide a writable file path.", exception.getMessage());
    }

    @Test
    void task02RejectsMissingInputPath() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> serializationSupport.read(null, User.class, Set.of(User.class))
        );
        assertEquals("Missing input file path. Provide a readable serialized file.", exception.getMessage());
    }

    @Test
    void task02UserRejectsBlankFields() {
        ValidationException nicknameException = assertThrows(
            ValidationException.class,
            () -> new User(" ", "pass123")
        );
        ValidationException nullNicknameException = assertThrows(
            ValidationException.class,
            () -> new User(null, "pass123")
        );
        ValidationException passwordException = assertThrows(
            ValidationException.class,
            () -> new User("ivan", " ")
        );
        ValidationException nullPasswordException = assertThrows(
            ValidationException.class,
            () -> new User("ivan", null)
        );

        assertEquals("Invalid nickname value. Expected a non-blank nickname.", nicknameException.getMessage());
        assertEquals("Invalid nickname value. Expected a non-blank nickname.", nullNicknameException.getMessage());
        assertEquals("Invalid password value. Expected a non-blank password.", passwordException.getMessage());
        assertEquals("Invalid password value. Expected a non-blank password.", nullPasswordException.getMessage());
    }

    @Test
    void task03RoundTripsArchivedStudent(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("student.bin");
        archiveService.write(file, new ArchivedStudent("Maria Petrova", 20, 5.75, "female"));

        ArchivedObject object = archiveService.read(file);

        assertInstanceOf(ArchivedStudent.class, object);
        assertEquals("ArchivedStudent{name='Maria Petrova', age=20, grade=5.75, gender='female'}", object.describe());
    }

    @Test
    void task03RoundTripsArchivedPoint(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("point.bin");
        archiveService.write(file, new ArchivedPoint(3.5, -2.25));

        ArchivedObject object = archiveService.read(file);

        assertInstanceOf(ArchivedPoint.class, object);
        assertEquals("ArchivedPoint{x=3.5, y=-2.25}", object.describe());
    }

    @Test
    void task03RoundTripsArchivedTime(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("time.bin");
        archiveService.write(file, new ArchivedTime(12, 30, 45, 120));

        ArchivedObject object = archiveService.read(file);

        assertInstanceOf(ArchivedTime.class, object);
        assertEquals("ArchivedTime{hour=12, minute=30, second=45, millisecond=120}", object.describe());
    }

    @Test
    void task03RejectsMissingSerializedFile(@TempDir Path tempDir) {
        Path file = tempDir.resolve("missing.bin");

        ValidationException exception = assertThrows(ValidationException.class, () -> archiveService.read(file));
        assertEquals(
            "Serialized file '" + file + "' was not found. Provide an existing file.",
            exception.getMessage()
        );
    }

    @Test
    void task03ArchivedStudentRejectsInvalidFields() {
        ValidationException nameException = assertThrows(
            ValidationException.class,
            () -> new ArchivedStudent(" ", 20, 5.5, "female")
        );
        ValidationException nullNameException = assertThrows(
            ValidationException.class,
            () -> new ArchivedStudent(null, 20, 5.5, "female")
        );
        ValidationException ageException = assertThrows(
            ValidationException.class,
            () -> new ArchivedStudent("Maria", -1, 5.5, "female")
        );
        ValidationException gradeException = assertThrows(
            ValidationException.class,
            () -> new ArchivedStudent("Maria", 20, Double.NaN, "female")
        );
        ValidationException negativeGradeException = assertThrows(
            ValidationException.class,
            () -> new ArchivedStudent("Maria", 20, -1.0d, "female")
        );
        ValidationException genderException = assertThrows(
            ValidationException.class,
            () -> new ArchivedStudent("Maria", 20, 5.5, " ")
        );
        ValidationException nullGenderException = assertThrows(
            ValidationException.class,
            () -> new ArchivedStudent("Maria", 20, 5.5, null)
        );

        assertEquals("Invalid student name value. Expected a non-blank name.", nameException.getMessage());
        assertEquals("Invalid student name value. Expected a non-blank name.", nullNameException.getMessage());
        assertEquals("Invalid student age value '-1'. Expected a non-negative integer.", ageException.getMessage());
        assertEquals(
            "Invalid student grade value 'NaN'. Expected a non-negative number.",
            gradeException.getMessage()
        );
        assertEquals(
            "Invalid student grade value '-1.0'. Expected a non-negative number.",
            negativeGradeException.getMessage()
        );
        assertEquals("Invalid student gender value. Expected a non-blank gender.", genderException.getMessage());
        assertEquals("Invalid student gender value. Expected a non-blank gender.", nullGenderException.getMessage());
    }

    @Test
    void task03ArchivedPointRejectsNonFiniteCoordinates() {
        ValidationException exception = assertThrows(
            ValidationException.class,
            () -> new ArchivedPoint(Double.POSITIVE_INFINITY, 1.0d)
        );
        ValidationException secondException = assertThrows(
            ValidationException.class,
            () -> new ArchivedPoint(1.0d, Double.NEGATIVE_INFINITY)
        );
        assertEquals("Invalid point coordinate value. Expected finite numeric coordinates.", exception.getMessage());
        assertEquals("Invalid point coordinate value. Expected finite numeric coordinates.", secondException.getMessage());
    }

    @Test
    void task03ArchivedTimeRejectsOutOfRangeFields() {
        ValidationException negativeHourException = assertThrows(
            ValidationException.class,
            () -> new ArchivedTime(-1, 0, 0, 0)
        );
        ValidationException hourException = assertThrows(
            ValidationException.class,
            () -> new ArchivedTime(24, 0, 0, 0)
        );
        ValidationException negativeMinuteException = assertThrows(
            ValidationException.class,
            () -> new ArchivedTime(10, -1, 0, 0)
        );
        ValidationException minuteException = assertThrows(
            ValidationException.class,
            () -> new ArchivedTime(10, 60, 0, 0)
        );
        ValidationException negativeSecondException = assertThrows(
            ValidationException.class,
            () -> new ArchivedTime(10, 0, -1, 0)
        );
        ValidationException secondException = assertThrows(
            ValidationException.class,
            () -> new ArchivedTime(10, 0, 60, 0)
        );
        ValidationException negativeMillisecondException = assertThrows(
            ValidationException.class,
            () -> new ArchivedTime(10, 0, 0, -1)
        );
        ValidationException millisecondException = assertThrows(
            ValidationException.class,
            () -> new ArchivedTime(10, 0, 0, 1000)
        );

        assertEquals("Invalid hour value '-1'. Expected a value from 0 to 23.", negativeHourException.getMessage());
        assertEquals("Invalid hour value '24'. Expected a value from 0 to 23.", hourException.getMessage());
        assertEquals("Invalid minute value '-1'. Expected a value from 0 to 59.", negativeMinuteException.getMessage());
        assertEquals("Invalid minute value '60'. Expected a value from 0 to 59.", minuteException.getMessage());
        assertEquals("Invalid second value '-1'. Expected a value from 0 to 59.", negativeSecondException.getMessage());
        assertEquals("Invalid second value '60'. Expected a value from 0 to 59.", secondException.getMessage());
        assertEquals(
            "Invalid millisecond value '-1'. Expected a value from 0 to 999.",
            negativeMillisecondException.getMessage()
        );
        assertEquals(
            "Invalid millisecond value '1000'. Expected a value from 0 to 999.",
            millisecondException.getMessage()
        );
    }
}
