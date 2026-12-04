
package Multithreading;

import java.util.*;

public class OnlineOrderProcessing {

    static class OrderTask implements Runnable {

        private final int orderId;
        private volatile boolean completed;

        OrderTask(int orderId) {
            this.orderId = orderId;
        }

        @Override
        public void run() {

            System.out.println(
                    "Processing Order: " + orderId
                            + " | Thread: "
                            + Thread.currentThread().getName());

            completed = true;
        }

        boolean isCompleted() {
            return completed;
        }
    }

    public static List<OrderTask> processOrders(int[] orderIds)
            throws InterruptedException {

        List<OrderTask> tasks = new ArrayList<>();
        List<Thread> threads = new ArrayList<>();

        for (int orderId : orderIds) {

            OrderTask task = new OrderTask(orderId);
            Thread thread = new Thread(task);

            tasks.add(task);
            threads.add(thread);

            thread.start();
        }

        // Wait for every order-processing thread
        for (Thread thread : threads) {
            thread.join();
        }

        return tasks;
    }

    public static void main(String[] args)
            throws InterruptedException {

        int[] orders = {101, 102, 103, 104};

        System.out.println("===== ORDER PROCESSING =====");

        List<OrderTask> tasks = processOrders(orders);

        System.out.println("\n===== ORDER STATUS =====");

        for (OrderTask task : tasks) {
            System.out.println(
                    "Order Completed: " + task.isCompleted());
        }
    }
}

