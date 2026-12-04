
package FileIO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class DocumentBackupSystemTest {

    @TempDir
    Path tempDir;

    @Test
    void testCreateBackup() throws IOException {

        Path source = tempDir.resolve("document.txt");
        Path destination = tempDir.resolve("backup.txt");

        Files.write(source, "Important document".getBytes());

        DocumentBackupSystem.createBackup(
                source.toString(), destination.toString());

        assertEquals(
                "Important document",
                new String(Files.readAllBytes(destination))
        );
    }

    @Test
    void testMissingSourceFile() {

        Path source = tempDir.resolve("missing.txt");
        Path destination = tempDir.resolve("backup.txt");

        assertThrows(
                IOException.class,
                () -> DocumentBackupSystem.createBackup(
                        source.toString(), destination.toString())
        );
    }

    @Test
    void testSourceAndDestinationSame() throws IOException {

        Path source = tempDir.resolve("document.txt");

        Files.write(source, "Important".getBytes());

        assertThrows(
                IllegalArgumentException.class,
                () -> DocumentBackupSystem.createBackup(
                        source.toString(), source.toString())
        );
    }
}
