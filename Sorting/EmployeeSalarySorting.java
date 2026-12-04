/*
 * Scenario: Employee Salary Sorting System
 *
 * A company wants to arrange employee salaries in ascending order.
 *
 * Requirements:
 * 1. Store employee salaries in an integer array.
 * 2. Implement Quick Sort using recursion.
 * 3. Select the last element as the pivot.
 * 4. Place smaller elements on the left of the pivot.
 * 5. Place greater elements on the right of the pivot.
 * 6. Recursively sort both partitions.
 * 7. Display the sorted salaries.
 *
 * Algorithm:
 * 1. Select a pivot element.
 * 2. Partition the array around the pivot.
 * 3. Place smaller elements before the pivot.
 * 4. Place larger elements after the pivot.
 * 5. Recursively sort both partitions.
 */

public class EmployeeSalarySorting {

    static void quickSort(int[] salaries, int low, int high) {

        if (low < high) {

            // Find the correct position of the pivot.
            int pivotIndex = partition(salaries, low, high);

            // Sort the left partition.
            quickSort(salaries, low, pivotIndex - 1);

            // Sort the right partition.
            quickSort(salaries, pivotIndex + 1, high);
        }
    }

    static int partition(int[] salaries, int low, int high) {

        // Select the last element as pivot.
        int pivot = salaries[high];

        int i = low - 1;

        for (int j = low; j < high; j++) {

            // Place smaller elements before the pivot.
            if (salaries[j] <= pivot) {

                i++;

                int temp = salaries[i];
                salaries[i] = salaries[j];
                salaries[j] = temp;
            }
        }

        // Place pivot in its correct position.
        int temp = salaries[i + 1];
        salaries[i + 1] = salaries[high];
        salaries[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        int[] salaries = {45000, 25000, 60000, 30000, 55000, 40000};

        System.out.println("Before Sorting:");

        for (int salary : salaries) {
            System.out.print(salary + " ");
        }

        quickSort(salaries, 0, salaries.length - 1);

        System.out.println("\nAfter Sorting:");

        for (int salary : salaries) {
            System.out.print(salary + " ");
        }
    }
}