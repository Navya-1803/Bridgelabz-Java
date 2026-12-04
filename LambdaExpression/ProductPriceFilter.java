
import java.util.*;
import java.util.function.Predicate;

/*
 * Scenario: Online Shopping Product Filter
 *
 * Use Predicate and a lambda expression to filter
 * products based on their prices.
 */

public class ProductPriceFilter {

    public static void main(String[] args) {

        List<Integer> prices =
                Arrays.asList(500, 1500, 2500, 800, 3000);

        Predicate<Integer> expensiveProduct =
                price -> price > 1000;

        System.out.println("Products above Rs. 1000:");

        for (Integer price : prices) {

            if (expensiveProduct.test(price)) {
                System.out.println(price);
            }
        }
    }
}
