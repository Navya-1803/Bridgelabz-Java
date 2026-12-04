
import java.util.*;
import java.util.function.Predicate;
import java.util.function.Consumer;

/*
 * Scenario: Food Delivery Order Management
 *
 * Use multiple functional interfaces and lambda expressions
 * to filter, sort, and display food orders.
 */

class Order {

    String itemName;
    double price;

    Order(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
    }
}

public class FoodDeliveryOrderSystem {

    public static void main(String[] args) {

        List<Order> orders = new ArrayList<>();

        orders.add(new Order("Pizza", 350));
        orders.add(new Order("Burger", 150));
        orders.add(new Order("Pasta", 250));
        orders.add(new Order("Sandwich", 120));
        orders.add(new Order("Biryani", 300));

        // Filter orders costing more than 200
        Predicate<Order> expensiveOrder =
                order -> order.price > 200;

        // Display order information
        Consumer<Order> displayOrder =
                order -> System.out.println(
                        order.itemName + " - Rs. " + order.price
                );

        System.out.println("Eligible Orders:");

        orders.stream()
                .filter(expensiveOrder)
                .sorted((o1, o2) ->
                        Double.compare(o1.price, o2.price))
                .forEach(displayOrder);
    }
}
