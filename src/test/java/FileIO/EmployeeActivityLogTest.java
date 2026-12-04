
package FileIO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeActivityLogTest {

    @TempDir
    Path tempDir;

    @Test
    void testLogActivity() throws IOException {

        Path file = tempDir.resolve("activity.log");

        EmployeeActivityLog.logActivity(
                file.toString(), "EMP101", "Logged In");

        assertEquals(
                "EMP101 - Logged In\n",
                EmployeeActivityLog.readLogs(file.toString())
        );
    }

    @Test
    void testAppendMultipleActivities() throws IOException {

        Path file = tempDir.resolve("activity.log");

        EmployeeActivityLog.logActivity(
                file.toString(), "EMP101", "Logged In");

        EmployeeActivityLog.logActivity(
                file.toString(), "EMP101", "Completed Task");

        String result =
                EmployeeActivityLog.readLogs(file.toString());

        assertTrue(result.contains("Logged In"));
        assertTrue(result.contains("Completed Task"));
    }

    @Test
    void testEmptyEmployeeId() {

        Path file = tempDir.resolve("activity.log");

        assertThrows(
                IllegalArgumentException.class,
                () -> EmployeeActivityLog.logActivity(
                        file.toString(), "", "Logged In")
        );
    }
}
