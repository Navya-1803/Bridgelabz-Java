
package Multithreading;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OnlineOrderProcessingTest {

    @Test
    void testAllOrdersAreProcessed() throws InterruptedException {

        int[] orders = {101, 102, 103};

        List<OnlineOrderProcessing.OrderTask> tasks =
                OnlineOrderProcessing.processOrders(orders);

        assertEquals(3, tasks.size());

        for (OnlineOrderProcessing.OrderTask task : tasks) {
            assertTrue(task.isCompleted());
        }
    }

    @Test
    void testNoOrders() throws InterruptedException {

        List<OnlineOrderProcessing.OrderTask> tasks =
                OnlineOrderProcessing.processOrders(new int[]{});

        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSingleOrder() throws InterruptedException {

        List<OnlineOrderProcessing.OrderTask> tasks =
                OnlineOrderProcessing.processOrders(new int[]{101});

        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).isCompleted());
    }
}
