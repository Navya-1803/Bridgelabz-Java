
package Multithreading;

import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class StudentResultCalculationTest {

    @Test
    void testStudentPercentage()
            throws ExecutionException, InterruptedException {

        StudentResultCalculation.StudentResult task =
                new StudentResultCalculation.StudentResult(
                        "Rahul", new int[]{80, 90, 85});

        FutureTask<Double> future = new FutureTask<>(task);

        new Thread(future).start();

        assertEquals(85.0, future.get(), 0.001);
    }

    @Test
    void testSecondStudentPercentage()
            throws ExecutionException, InterruptedException {

        StudentResultCalculation.StudentResult task =
                new StudentResultCalculation.StudentResult(
                        "Priya", new int[]{95, 92, 98});

        FutureTask<Double> future = new FutureTask<>(task);

        new Thread(future).start();

        assertEquals(95.0, future.get(), 0.001);
    }

    @Test
    void testEmptyMarks() {

        StudentResultCalculation.StudentResult task =
                new StudentResultCalculation.StudentResult(
                        "Rahul", new int[]{});

        FutureTask<Double> future = new FutureTask<>(task);

        new Thread(future).start();

        assertThrows(
                ExecutionException.class,
                () -> future.get()
        );
    }

    @Test
    void testInvalidMarks() {

        StudentResultCalculation.StudentResult task =
                new StudentResultCalculation.StudentResult(
                        "Rahul", new int[]{80, 120});

        FutureTask<Double> future = new FutureTask<>(task);

        new Thread(future).start();

        assertThrows(
                ExecutionException.class,
                () -> future.get()
        );
    }
}
