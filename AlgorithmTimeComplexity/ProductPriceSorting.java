/*
 * Scenario: Online Shopping Price Sorting System
 *
 * An online shopping platform wants to arrange product prices
 * in ascending order.
 *
 * Requirements:
 * 1. Store product prices in an array.
 * 2. Implement Merge Sort using recursion.
 * 3. Divide the array into two halves.
 * 4. Sort both halves recursively.
 * 5. Merge the sorted halves.
 * 6. Display the final sorted prices.
 *
 * Algorithm:
 * Divide and Conquer
 *
 * Divide: Split the array into two halves.
 * Conquer: Recursively sort both halves.
 * Combine: Merge both sorted halves.
 */

public class ProductPriceSorting {

    static void mergeSort(int[] prices, int left, int right) {

        if (left < right) {

            int mid = left + (right - left) / 2;

            // Divide the array into two halves.
            mergeSort(prices, left, mid);
            mergeSort(prices, mid + 1, right);

            // Merge both sorted halves.
            merge(prices, left, mid, right);
        }
    }

    static void merge(int[] prices, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = prices[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = prices[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        // Compare elements and merge in sorted order.
        while (i < n1 && j < n2) {

            if (leftArray[i] <= rightArray[j]) {
                prices[k] = leftArray[i];
                i++;
            } else {
                prices[k] = rightArray[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from left array.
        while (i < n1) {
            prices[k] = leftArray[i];
            i++;
            k++;
        }

        // Copy remaining elements from right array.
        while (j < n2) {
            prices[k] = rightArray[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {

        int[] prices = {450, 120, 800, 250, 600, 100};

        System.out.println("Before Sorting:");

        for (int price : prices) {
            System.out.print(price + " ");
        }

        mergeSort(prices, 0, prices.length - 1);

        System.out.println("\nAfter Sorting:");

        for (int price : prices) {
            System.out.print(price + " ");
        }
    }
}