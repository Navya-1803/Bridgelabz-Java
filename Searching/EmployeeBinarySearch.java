/*
 * Scenario: Employee ID Search System
 *
 * A company maintains employee IDs in sorted ascending order.
 * The HR department wants to search for an employee efficiently.
 *
 * Requirements:
 * 1. Store employee IDs in a sorted array.
 * 2. Implement Binary Search.
 * 3. Find the middle element of the current search range.
 * 4. Eliminate half of the search range in each iteration.
 * 5. Return the index if the employee is found.
 * 6. Otherwise, return -1.
 *
 * Algorithm:
 * 1. Initialize left = 0 and right = array length - 1.
 * 2. Calculate the middle index.
 * 3. Compare the middle element with the target.
 * 4. Search the appropriate half.
 * 5. Repeat until found or the search range becomes empty.
 */

public class EmployeeBinarySearch {

    static int binarySearch(int[] employeeIds, int target) {

        int left = 0;
        int right = employeeIds.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (employeeIds[mid] == target) {
                return mid;
            }

            // Search the left half.
            else if (target < employeeIds[mid]) {
                right = mid - 1;
            }

            // Search the right half.
            else {
                left = mid + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] employeeIds = {
                101, 105, 110, 115, 120, 125, 130, 135
        };

        int target = 125;

        int result = binarySearch(employeeIds, target);

        if (result != -1) {
            System.out.println("Employee found at index: " + result);
        } else {
            System.out.println("Employee not found.");
        }
    }
}