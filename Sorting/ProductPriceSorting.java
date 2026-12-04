/*
 * Scenario: Product Price Arrangement System
 *
 * An online shopping platform wants to arrange product prices
 * in ascending order.
 *
 * Requirements:
 * 1. Store product prices in an integer array.
 * 2. Implement Selection Sort.
 * 3. Find the minimum element in the unsorted portion.
 * 4. Swap it with the first unsorted element.
 * 5. Repeat until the array is sorted.
 * 6. Display the sorted prices.
 *
 * Algorithm:
 * 1. Assume the first unsorted element is the minimum.
 * 2. Search for the actual minimum element.
 * 3. Swap the minimum with the first unsorted element.
 * 4. Move to the next position.
 * 5. Repeat until the array is sorted.
 */

public class ProductPriceSorting {

    static void selectionSort(int[] prices) {

        int n = prices.length;

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            // Find the smallest element in the unsorted portion.
            for (int j = i + 1; j < n; j++) {

                if (prices[j] < prices[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap the minimum element with the current element.
            int temp = prices[i];
            prices[i] = prices[minIndex];
            prices[minIndex] = temp;
        }
    }

    public static void main(String[] args) {

        int[] prices = {500, 200, 800, 100, 400, 300};

        System.out.println("Before Sorting:");

        for (int price : prices) {
            System.out.print(price + " ");
        }

        selectionSort(prices);

        System.out.println("\nAfter Sorting:");

        for (int price : prices) {
            System.out.print(price + " ");
        }
    }
}