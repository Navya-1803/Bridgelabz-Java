
package TDD;

import java.util.*;

public class ShoppingCart {

    private final Map<String, Double> products =
            new LinkedHashMap<>();

    public void addProduct(String name, double price) {

        if (name == null || name.trim().isEmpty()
                || price <= 0) {
            throw new IllegalArgumentException(
                    "Invalid product details");
        }

        products.put(name, price);
    }

    public void removeProduct(String name) {

        if (!products.containsKey(name)) {
            throw new IllegalArgumentException(
                    "Product not found");
        }

        products.remove(name);
    }

    public double calculateTotal() {

        double total = 0;

        for (double price : products.values()) {
            total += price;
        }

        return total;
    }

    public double applyDiscount(double percentage) {

        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException(
                    "Invalid discount percentage");
        }

        return calculateTotal()
                - calculateTotal() * percentage / 100;
    }

    public int getProductCount() {
        return products.size();
    }
}
