/*
 * Scenario: Employee ID Search System
 *
 * A company maintains employee IDs in sorted order.
 * The HR department needs to search for an employee ID efficiently.
 *
 * Requirements:
 * 1. Store employee IDs in a sorted array.
 * 2. Search for a given employee ID using Binary Search.
 * 3. If the ID exists, return its index.
 * 4. Otherwise, return -1.
 *
 * Algorithm:
 * 1. Find the middle element.
 * 2. If middle element equals target, return its index.
 * 3. If target is smaller, search the left half.
 * 4. If target is greater, search the right half.
 * 5. Repeat until the element is found or the range becomes empty.
 */

public class EmployeeSearchSystem {

    static int binarySearch(int[] ids, int target) {

        int left = 0;
        int right = ids.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (ids[mid] == target) {
                return mid;
            }

            // Search in the left half.
            else if (target < ids[mid]) {
                right = mid - 1;
            }

            // Search in the right half.
            else {
                left = mid + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] employeeIds = {101, 105, 110, 115, 120, 125, 130};

        int target = 120;

        int result = binarySearch(employeeIds, target);

        if (result != -1) {
            System.out.println("Employee found at index: " + result);
        } else {
            System.out.println("Employee ID not found.");
        }
    }
}