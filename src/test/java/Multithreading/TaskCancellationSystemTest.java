
package Multithreading;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskCancellationSystemTest {

    @Test
    void testReportCancellation() throws InterruptedException {

        boolean result = TaskCancellationSystem.cancelReport();

        assertTrue(result);
    }

    @Test
    void testCancellationResultIsBoolean()
            throws InterruptedException {

        boolean result = TaskCancellationSystem.cancelReport();

        assertNotNull(Boolean.valueOf(result));
        assertTrue(result);
    }
}
