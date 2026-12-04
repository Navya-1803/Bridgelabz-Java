import java.util.Queue;
import java.util.LinkedList;

/*
 * Scenario: Bank Customer Service Queue
 *
 * A bank serves customers in the order they arrive.
 *
 * Requirements:
 * 1. Use Queue to maintain customer order.
 * 2. Add customers using offer().
 * 3. Serve customers using poll().
 * 4. Use peek() to display the next customer.
 * 5. Display all waiting customers.
 * 6. Handle an empty queue.
 */

class BankQueue {

    private Queue<String> customers = new LinkedList<>();

    // Add a customer to the queue.
    public void addCustomer(String name) {
        customers.offer(name);
        System.out.println(name + " joined the queue.");
    }

    // Serve the first customer.
    public void serveCustomer() {

        if (!customers.isEmpty()) {

            String name = customers.poll();

            System.out.println("Serving Customer: " + name);

        } else {
            System.out.println("No customers waiting.");
        }
    }

    // Display the next customer.
    public void nextCustomer() {

        if (!customers.isEmpty()) {
            System.out.println("Next Customer: " + customers.peek());
        } else {
            System.out.println("Queue is empty.");
        }
    }

    // Display all waiting customers.
    public void displayQueue() {
        System.out.println("Waiting Customers: " + customers);
    }
}

public class BankCustomerQueue {

    public static void main(String[] args) {

        BankQueue bank = new BankQueue();

        bank.addCustomer("Rahul");
        bank.addCustomer("Priya");
        bank.addCustomer("Amit");
        bank.addCustomer("Sneha");

        System.out.println();

        bank.displayQueue();

        System.out.println("\nNext Customer:");
        bank.nextCustomer();

        System.out.println("\nServing Customers:");
        bank.serveCustomer();
        bank.serveCustomer();

        System.out.println("\nRemaining Queue:");
        bank.displayQueue();
    }
}