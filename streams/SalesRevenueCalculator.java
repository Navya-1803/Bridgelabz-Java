import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/*
 * Scenario: Sales Revenue Calculation
 *
 * An online shopping company wants to calculate
 * its total revenue from daily sales.
 *
 * Requirements:
 * 1. Store daily sales in a List.
 * 2. Use reduce() to calculate total revenue.
 * 3. Use max() to identify the highest sale.
 * 4. Display both results.
 */

public class SalesRevenueCalculator {

    public static void main(String[] args) {

        List<Integer> sales = Arrays.asList(
                5000, 8000, 3000, 12000, 7000
        );

        // Calculate total revenue.
        int totalRevenue = sales.stream()
                .reduce(0, (a, b) -> a + b);

        // Find the highest individual sale.
        Optional<Integer> highestSale = sales.stream()
                .max(Integer::compareTo);

        System.out.println("Total Revenue: Rs. " + totalRevenue);

        System.out.println("Highest Sale: Rs. "
                + highestSale.orElse(0));
    }
}