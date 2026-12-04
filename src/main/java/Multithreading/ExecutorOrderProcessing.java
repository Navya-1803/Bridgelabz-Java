
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ExecutorOrderProcessing {

    public static int processOrders(
            List<Integer> orderIds, int threadCount)
            throws InterruptedException {

        if (threadCount <= 0) {
            throw new IllegalArgumentException(
                    "Thread count must be positive");
        }

        ExecutorService executor =
                Executors.newFixedThreadPool(threadCount);

        AtomicInteger completedOrders = new AtomicInteger(0);

        try {
            for (int orderId : orderIds) {

                executor.submit(() -> {

                    System.out.println(
                            "Processing Order: " + orderId
                                    + " | Thread: "
                                    + Thread.currentThread().getName());

                    completedOrders.incrementAndGet();
                });
            }

        } finally {
            executor.shutdown();
        }

        // Wait for all submitted tasks
        if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
            executor.shutdownNow();

            throw new IllegalStateException(
                    "Order processing timed out");
        }

        return completedOrders.get();
    }

    public static void main(String[] args)
            throws InterruptedException {

        List<Integer> orders =
                Arrays.asList(101, 102, 103, 104, 105);

        System.out.println("===== EXECUTOR ORDER PROCESSING =====");

        int completed = processOrders(orders, 3);

        System.out.println("Completed Orders: " + completed);
    }
}
