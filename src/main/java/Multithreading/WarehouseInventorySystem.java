
package Multithreading;

import java.util.*;

public class WarehouseInventorySystem {

    static class Warehouse {

        private final Queue<String> products = new LinkedList<>();
        private final int capacity;

        Warehouse(int capacity) {

            if (capacity <= 0) {
                throw new IllegalArgumentException(
                        "Capacity must be positive");
            }

            this.capacity = capacity;
        }

        // Producer adds a product
        public synchronized void produce(String product)
                throws InterruptedException {

            while (products.size() == capacity) {
                wait();
            }

            products.add(product);

            System.out.println("Produced: " + product);

            notifyAll();
        }

        // Consumer removes a product
        public synchronized String consume()
                throws InterruptedException {

            while (products.isEmpty()) {
                wait();
            }

            String product = products.remove();

            System.out.println("Consumed: " + product);

            notifyAll();

            return product;
        }

        public synchronized int getSize() {
            return products.size();
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        Warehouse warehouse = new Warehouse(2);

        Thread producer = new Thread(() -> {

            try {
                warehouse.produce("Laptop");
                warehouse.produce("Mobile");
                warehouse.produce("Keyboard");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {

            try {
                Thread.sleep(100);

                warehouse.consume();
                warehouse.consume();
                warehouse.consume();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        System.out.println("===== WAREHOUSE SYSTEM =====");

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println("Remaining Products: "
                + warehouse.getSize());
    }
}
