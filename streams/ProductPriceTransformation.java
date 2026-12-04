import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Scenario: Product Price Transformation
 *
 * An e-commerce platform offers a 10% discount
 * on all products.
 *
 * Requirements:
 * 1. Store product prices in a List.
 * 2. Apply a 10% discount using map().
 * 3. Sort discounted prices in ascending order.
 * 4. Collect and display the final prices.
 */

public class ProductPriceTransformation {

    public static void main(String[] args) {

        List<Double> prices = Arrays.asList(
                1000.0, 500.0, 2500.0, 1500.0, 800.0
        );

        List<Double> discountedPrices = prices.stream()

                // Apply 10% discount.
                .map(price -> price * 0.90)

                // Sort prices in ascending order.
                .sorted()

                .collect(Collectors.toList());

        System.out.println("Discounted Product Prices:");

        discountedPrices.forEach(System.out::println);
    }
}