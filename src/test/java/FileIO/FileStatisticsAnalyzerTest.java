
package FileIO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileStatisticsAnalyzerTest {

    @TempDir
    Path tempDir;

    @Test
    void testAnalyzeFile() throws IOException {

        Path file = tempDir.resolve("article.txt");

        Files.write(
                file,
                "Java is powerful\nFile handling is useful".getBytes()
        );

        int[] result =
                FileStatisticsAnalyzer.analyzeFile(file.toString());

        assertEquals(2, result[0]);
        assertEquals(7, result[1]);
        assertEquals(39, result[2]);
    }

    @Test
    void testEmptyFile() throws IOException {

        Path file = tempDir.resolve("empty.txt");

        Files.createFile(file);

        int[] result =
                FileStatisticsAnalyzer.analyzeFile(file.toString());

        assertEquals(0, result[0]);
        assertEquals(0, result[1]);
        assertEquals(0, result[2]);
    }

    @Test
    void testSingleLine() throws IOException {

        Path file = tempDir.resolve("single.txt");

        Files.write(file, "Hello Java".getBytes());

        int[] result =
                FileStatisticsAnalyzer.analyzeFile(file.toString());

        assertEquals(1, result[0]);
        assertEquals(2, result[1]);
        assertEquals(10, result[2]);
    }
}
