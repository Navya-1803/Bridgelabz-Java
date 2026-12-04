
package Multithreading;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class ExecutorOrderProcessingTest {

    @Test
    void testProcessMultipleOrders() throws InterruptedException {

        int result = ExecutorOrderProcessing.processOrders(
                Arrays.asList(101, 102, 103, 104), 2);

        assertEquals(4, result);
    }

    @Test
    void testEmptyOrderList() throws InterruptedException {

        int result = ExecutorOrderProcessing.processOrders(
                Collections.emptyList(), 2);

        assertEquals(0, result);
    }

    @Test
    void testSingleOrder() throws InterruptedException {

        int result = ExecutorOrderProcessing.processOrders(
                Collections.singletonList(101), 1);

        assertEquals(1, result);
    }

    @Test
    void testInvalidThreadCount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> ExecutorOrderProcessing.processOrders(
                        Arrays.asList(101), 0)
        );
    }
}
