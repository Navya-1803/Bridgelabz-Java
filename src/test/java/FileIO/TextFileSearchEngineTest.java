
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

class TextFileSearchEngineTest {

    @TempDir
    Path tempDir;

    @Test
    void testSearchKeyword() throws IOException {

        Path file = tempDir.resolve("company.txt");

        Files.write(
                file,
                Arrays.asList(
                        "Java is powerful",
                        "Python is popular",
                        "Java supports OOP"
                )
        );

        List<String> result =
                TextFileSearchEngine.searchKeyword(
                        file.toString(), "Java");

        assertEquals(2, result.size());

        assertEquals(
                "Line 1: Java is powerful",
                result.get(0)
        );

        assertEquals(
                "Line 3: Java supports OOP",
                result.get(1)
        );
    }

    @Test
    void testCaseInsensitiveSearch() throws IOException {

        Path file = tempDir.resolve("company.txt");

        Files.write(
                file,
                Arrays.asList("java", "JAVA", "Python")
        );

        List<String> result =
                TextFileSearchEngine.searchKeyword(
                        file.toString(), "Java");

        assertEquals(2, result.size());
    }

    @Test
    void testNoMatchingKeyword() throws IOException {

        Path file = tempDir.resolve("company.txt");

        Files.write(file, Arrays.asList("Python is popular"));

        List<String> result =
                TextFileSearchEngine.searchKeyword(
                        file.toString(), "Java");

        assertEquals(Collections.emptyList(), result);
    }

    @Test
    void testEmptyKeyword() {

        Path file = tempDir.resolve("company.txt");

        assertThrows(
                IllegalArgumentException.class,
                () -> TextFileSearchEngine.searchKeyword(
                        file.toString(), "")
        );
    }
}
