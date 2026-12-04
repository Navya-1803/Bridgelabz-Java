/*
 * Scenario: Library Book Arrangement System
 *
 * A librarian wants to arrange book accession numbers
 * in ascending order.
 *
 * Requirements:
 * 1. Store book accession numbers in an array.
 * 2. Implement Insertion Sort.
 * 3. Select the current element as the key.
 * 4. Compare the key with previous elements.
 * 5. Shift larger elements towards the right.
 * 6. Insert the key into its correct position.
 *
 * Algorithm:
 * 1. Assume the first element is already sorted.
 * 2. Pick the next element.
 * 3. Compare it with elements in the sorted portion.
 * 4. Shift larger elements to the right.
 * 5. Insert the selected element in the correct position.
 */

public class LibraryBookSorting {

    static void insertionSort(int[] bookIds) {

        for (int i = 1; i < bookIds.length; i++) {

            int key = bookIds[i];

            int j = i - 1;

            // Shift elements greater than key to the right.
            while (j >= 0 && bookIds[j] > key) {

                bookIds[j + 1] = bookIds[j];

                j--;
            }

            // Insert key into its correct position.
            bookIds[j + 1] = key;
        }
    }

    public static void main(String[] args) {

        int[] bookIds = {45, 12, 30, 8, 25, 10};

        System.out.println("Before Sorting:");

        for (int id : bookIds) {
            System.out.print(id + " ");
        }

        insertionSort(bookIds);

        System.out.println("\nAfter Sorting:");

        for (int id : bookIds) {
            System.out.print(id + " ");
        }
    }
}