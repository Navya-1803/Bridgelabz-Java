
import java.util.*;
import java.util.function.*;

public class DynamicProductDiscountEngine {

    static class Product {
        String productId;
        String name;
        String category;
        double price;
        String membership;

        Product(String productId, String name, String category,
                double price, String membership) {

            if (price <= 0) {
                throw new IllegalArgumentException("Price must be positive");
            }

            this.productId = productId;
            this.name = name;
            this.category = category;
            this.price = price;
            this.membership = membership;
        }
    }

    // Custom functional interface
    @FunctionalInterface
    interface DiscountPolicy {
        double getDiscount(Product product);
    }

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product("P101", "Laptop", "ELECTRONICS",
                        80000, "PLATINUM"),

                new Product("P102", "Shirt", "FASHION",
                        2000, "GOLD"),

                new Product("P103", "Rice", "GROCERY",
                        3000, "SILVER"),

                new Product("P104", "Mobile", "ELECTRONICS",
                        60000, "GOLD")
        );

        // Membership discount policy
        DiscountPolicy membershipPolicy = p -> {
            switch (p.membership) {
                case "SILVER": return 5;
                case "GOLD": return 10;
                case "PLATINUM": return 15;
                default: return 0;
            }
        };

        // Category discount policy
        DiscountPolicy categoryPolicy = p -> {
            switch (p.category) {
                case "ELECTRONICS": return 5;
                case "FASHION": return 10;
                case "GROCERY": return 2;
                default: return 0;
            }
        };

        // Combine discount percentages
        BinaryOperator<Double> combineDiscounts =
                (first, second) -> Math.min(25, first + second);

        // Calculate final discounted price
        BiFunction<Double, Double, Double> calculatePrice =
                (price, discount) ->
                        price - (price * discount / 100);

        // Apply additional ₹100 discount only once
        UnaryOperator<Double> extraDiscount =
                price -> price > 5000 ? price - 100 : price;

        System.out.println("========== PRODUCT INVOICES ==========");

        products.forEach(p -> {

            double membershipDiscount =
                    membershipPolicy.getDiscount(p);

            double categoryDiscount =
                    categoryPolicy.getDiscount(p);

            double totalDiscount = combineDiscounts.apply(
                    membershipDiscount, categoryDiscount);

            double discountedPrice =
                    calculatePrice.apply(p.price, totalDiscount);

            double finalPrice =
                    extraDiscount.apply(discountedPrice);

            finalPrice = Math.max(0, finalPrice);

            System.out.println("\nProduct: " + p.name);
            System.out.println("Original Price: " + p.price);
            System.out.println("Membership Discount: "
                    + membershipDiscount + "%");
            System.out.println("Category Discount: "
                    + categoryDiscount + "%");
            System.out.println("Combined Discount: "
                    + totalDiscount + "%");
            System.out.println("Final Price: " + finalPrice);
        });
    }
}
