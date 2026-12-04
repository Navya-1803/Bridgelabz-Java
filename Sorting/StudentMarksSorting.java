/*
 * Scenario: Student Marks Sorting System
 *
 * A college wants to arrange student marks in ascending order.
 *
 * Requirements:
 * 1. Store student marks in an integer array.
 * 2. Implement Bubble Sort.
 * 3. Compare adjacent elements.
 * 4. Swap elements if they are in the wrong order.
 * 5. Repeat until the entire array is sorted.
 * 6. Display the sorted marks.
 *
 * Algorithm:
 * 1. Start from the first element.
 * 2. Compare adjacent elements.
 * 3. Swap if the first element is greater.
 * 4. After each pass, the largest element moves to the end.
 * 5. Repeat until the array is sorted.
 */

public class StudentMarksSorting {

    static void bubbleSort(int[] marks) {

        int n = marks.length;

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                // Compare adjacent elements.
                if (marks[j] > marks[j + 1]) {

                    // Swap the elements.
                    int temp = marks[j];
                    marks[j] = marks[j + 1];
                    marks[j + 1] = temp;

                    swapped = true;
                }
            }

            // Stop early if no swaps occurred.
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {

        int[] marks = {85, 45, 90, 65, 30, 75};

        System.out.println("Before Sorting:");

        for (int mark : marks) {
            System.out.print(mark + " ");
        }

        bubbleSort(marks);

        System.out.println("\nAfter Sorting:");

        for (int mark : marks) {
            System.out.print(mark + " ");
        }
    }
}