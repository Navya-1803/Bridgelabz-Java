
package FileIO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class StudentRecordManagementTest {

    @TempDir
    Path tempDir;

    @Test
    void testAddStudent() throws IOException {

        Path file = tempDir.resolve("students.txt");

        StudentRecordManagement.addStudent(
                file.toString(), "S101", "Rahul", 85);

        assertEquals(
                "S101,Rahul,85.0\n",
                StudentRecordManagement.readStudents(file.toString())
        );
    }

    @Test
    void testMultipleStudents() throws IOException {

        Path file = tempDir.resolve("students.txt");

        StudentRecordManagement.addStudent(
                file.toString(), "S101", "Rahul", 85);

        StudentRecordManagement.addStudent(
                file.toString(), "S102", "Priya", 92);

        String result =
                StudentRecordManagement.readStudents(file.toString());

        assertTrue(result.contains("S101,Rahul,85.0"));
        assertTrue(result.contains("S102,Priya,92.0"));
    }

    @Test
    void testInvalidMarks() {

        Path file = tempDir.resolve("students.txt");

        assertThrows(
                IllegalArgumentException.class,
                () -> StudentRecordManagement.addStudent(
                        file.toString(), "S101", "Rahul", 120)
        );
    }
}
