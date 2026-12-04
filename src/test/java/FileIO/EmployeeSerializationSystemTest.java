
package FileIO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeSerializationSystemTest {

    @TempDir
    Path tempDir;

    @Test
    void testSerializeAndDeserialize()
            throws IOException, ClassNotFoundException {

        Path file = tempDir.resolve("employees.dat");

        List<EmployeeSerializationSystem.Employee> employees =
                Arrays.asList(
                        new EmployeeSerializationSystem.Employee(
                                "EMP101", "Rahul", 50000),
                        new EmployeeSerializationSystem.Employee(
                                "EMP102", "Priya", 60000)
                );

        EmployeeSerializationSystem.saveEmployees(
                file.toString(), employees);

        List<EmployeeSerializationSystem.Employee> restored =
                EmployeeSerializationSystem.loadEmployees(
                        file.toString());

        assertEquals(2, restored.size());

        assertEquals("Rahul", restored.get(0).name);

        assertEquals(60000.0, restored.get(1).salary, 0.001);
    }

    @Test
    void testEmptyEmployeeList()
            throws IOException, ClassNotFoundException {

        Path file = tempDir.resolve("employees.dat");

        EmployeeSerializationSystem.saveEmployees(
                file.toString(),
                java.util.Collections.emptyList()
        );

        List<EmployeeSerializationSystem.Employee> restored =
                EmployeeSerializationSystem.loadEmployees(
                        file.toString());

        assertTrue(restored.isEmpty());
    }

    @Test
    void testInvalidEmployee() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new EmployeeSerializationSystem.Employee(
                        "EMP101", "Rahul", -1000)
        );
    }
}
