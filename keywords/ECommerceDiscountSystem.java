/*
 * Scenario: E-Commerce Product Discount System
 *
 * An e-commerce platform offers different discounts
 * based on product categories.
 *
 * Requirements:
 * 1. Product is the parent class.
 * 2. this initializes current object variables.
 * 3. Electronics and Clothing inherit Product.
 * 4. super initializes parent class variables.
 * 5. displayProductDetails() is final and cannot be overridden.
 * 6. Each subclass calculates discounts differently.
 * 7. instanceof identifies the actual product type.
 */

// Parent class.
class Product {

    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Final method cannot be overridden by subclasses.
    final void displayProductDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Original Price: Rs. " + price);
    }
}

// Electronics subclass.
class Electronics extends Product {

    Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    double calculateFinalPrice() {
        return price - (price * 0.10);
    }
}

// Clothing subclass.
class Clothing extends Product {

    Clothing(int id, String name, double price) {
        super(id, name, price);
    }

    double calculateFinalPrice() {
        return price - (price * 0.20);
    }
}

public class ECommerceDiscountSystem {

    public static void main(String[] args) {

        // Parent class array stores different product objects.
        Product[] products = {
                new Electronics(101, "Laptop", 60000),
                new Clothing(102, "Jacket", 3000),
                new Electronics(103, "Smartphone", 25000),
                new Clothing(104, "Shoes", 4000)
        };

        for (Product product : products) {

            System.out.println("\n===== PRODUCT DETAILS =====");

            product.displayProductDetails();

            // Identify the actual object type.
            if (product instanceof Electronics) {

                Electronics e = (Electronics) product;

                System.out.println("Category: Electronics");
                System.out.println("Discount: 10%");
                System.out.println("Final Price: Rs. " +
                        e.calculateFinalPrice());

            } else if (product instanceof Clothing) {

                Clothing c = (Clothing) product;

                System.out.println("Category: Clothing");
                System.out.println("Discount: 20%");
                System.out.println("Final Price: Rs. " +
                        c.calculateFinalPrice());
            }
        }
    }
}