
package FileIO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MultipleFileMergerTest {

    @TempDir
    Path tempDir;

    @Test
    void testMergeMultipleFiles() throws IOException {

        Path file1 = tempDir.resolve("branch1.txt");
        Path file2 = tempDir.resolve("branch2.txt");
        Path destination = tempDir.resolve("combined.txt");

        Files.write(file1, Arrays.asList("Sales: 10000"));
        Files.write(file2, Arrays.asList("Sales: 20000"));

        List<String> sources = Arrays.asList(
                file1.toString(),
                file2.toString()
        );

        MultipleFileMerger.mergeFiles(
                sources, destination.toString());

        String result = new String(
                Files.readAllBytes(destination));

        assertEquals(
                "Sales: 10000\n----------\nSales: 20000\n",
                result
        );
    }

    @Test
    void testMissingSourceFile() {

        Path missing = tempDir.resolve("missing.txt");
        Path destination = tempDir.resolve("combined.txt");

        assertThrows(
                IOException.class,
                () -> MultipleFileMerger.mergeFiles(
                        Arrays.asList(missing.toString()),
                        destination.toString())
        );
    }

    @Test
    void testEmptySourceList() {

        Path destination = tempDir.resolve("combined.txt");

        assertThrows(
                IllegalArgumentException.class,
                () -> MultipleFileMerger.mergeFiles(
                        Collections.emptyList(),
                        destination.toString())
        );
    }

    @Test
    void testDestinationCannotBeSource() throws IOException {

        Path source = tempDir.resolve("branch1.txt");

        Files.write(source, Arrays.asList("Sales: 10000"));

        assertThrows(
                IllegalArgumentException.class,
                () -> MultipleFileMerger.mergeFiles(
                        Arrays.asList(source.toString()),
                        source.toString())
        );

        assertEquals(
                "Sales: 10000",
                new String(Files.readAllBytes(source)).trim()
        );
    }
}
