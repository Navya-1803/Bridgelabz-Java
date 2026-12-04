import java.util.HashMap;
import java.util.Map;

/*
 * Scenario: Duplicate Product Identifier Detection
 *
 * An e-commerce company wants to identify duplicate product IDs.
 *
 * Requirements:
 * 1. Store product IDs in an array.
 * 2. Use HashMap to count occurrences.
 * 3. Identify product IDs appearing more than once.
 * 4. Display duplicate IDs and their frequencies.
 */

public class DuplicateProductDetector {

    public static void main(String[] args) {

        int[] productIds = {
                501, 502, 503, 501, 504, 502, 505, 501
        };

        HashMap<Integer, Integer> productCount = new HashMap<>();

        // Calculate frequency of product IDs.
        for (int id : productIds) {
            productCount.put(id, productCount.getOrDefault(id, 0) + 1);
        }

        boolean duplicateFound = false;

        System.out.println("Duplicate Product IDs:");

        for (Map.Entry<Integer, Integer> entry : productCount.entrySet()) {

            if (entry.getValue() > 1) {

                System.out.println("Product ID: " + entry.getKey()
                        + " | Count: " + entry.getValue());

                duplicateFound = true;
            }
        }

        if (!duplicateFound) {
            System.out.println("No duplicate product IDs found.");
        }
    }
}