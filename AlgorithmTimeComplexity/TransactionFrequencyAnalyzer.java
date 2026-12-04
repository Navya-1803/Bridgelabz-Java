import java.util.HashMap;
import java.util.Map;

/*
 * Scenario: Online Banking Transaction Analysis
 *
 * A bank wants to identify the frequency of transaction amounts.
 *
 * Requirements:
 * 1. Store transaction amounts in an array.
 * 2. Use HashMap to store amount-frequency pairs.
 * 3. Traverse the transaction array.
 * 4. Increment the frequency if the amount already exists.
 * 5. Otherwise, insert the amount with frequency 1.
 * 6. Display the frequency of each transaction amount.
 *
 * Algorithm:
 * 1. Create an empty HashMap.
 * 2. Traverse each transaction amount.
 * 3. Use getOrDefault() to get its existing frequency.
 * 4. Increment the frequency by one.
 * 5. Store the updated frequency.
 */

public class TransactionFrequencyAnalyzer {

    public static void main(String[] args) {

        int[] transactions = {
                500, 1000, 500, 2000, 1000, 500, 3000
        };

        HashMap<Integer, Integer> frequencyMap = new HashMap<>();

        // Count the frequency of each transaction amount.
        for (int amount : transactions) {

            int count = frequencyMap.getOrDefault(amount, 0);

            frequencyMap.put(amount, count + 1);
        }

        System.out.println("Transaction Frequency:");

        for (Map.Entry<Integer, Integer> entry :
                frequencyMap.entrySet()) {

            System.out.println(
                    "Amount: " + entry.getKey()
                            + " | Frequency: " + entry.getValue()
            );
        }
    }
}