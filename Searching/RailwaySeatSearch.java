/*
 * Scenario: Railway Passenger Seat Search System
 *
 * A railway reservation system stores available seat numbers
 * in sorted ascending order.
 *
 * Requirements:
 * 1. Store available seat numbers in a sorted array.
 * 2. Implement Jump Search.
 * 3. Calculate the jump size using square root of array length.
 * 4. Jump through blocks until the target block is identified.
 * 5. Perform Linear Search inside the identified block.
 * 6. Return the index if the seat is found.
 * 7. Otherwise, return -1.
 *
 * Algorithm:
 * 1. Calculate jump size = sqrt(n).
 * 2. Jump ahead by the calculated block size.
 * 3. Find the block where the target may exist.
 * 4. Perform Linear Search within that block.
 * 5. Return the matching index or -1.
 */

public class RailwaySeatSearch {

    static int jumpSearch(int[] seats, int target) {

        int n = seats.length;

        if (n == 0) {
            return -1;
        }

        int jump = (int) Math.sqrt(n);

        int start = 0;
        int end = jump;

        // Jump between blocks to identify the target block.
        while (start < n && seats[Math.min(end, n) - 1] < target) {

            start = end;
            end += jump;

            if (start >= n) {
                return -1;
            }
        }

        // Search linearly inside the identified block.
        for (int i = start; i < Math.min(end, n); i++) {

            if (seats[i] == target) {
                return i;
            }

            if (seats[i] > target) {
                return -1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] availableSeats = {
                101, 102, 103, 104, 105,
                106, 107, 108, 109, 110,
                111, 112, 113, 114, 115,
                116
        };

        int target = 112;

        int result = jumpSearch(availableSeats, target);

        if (result != -1) {
            System.out.println("Seat available at index: " + result);
            System.out.println("Seat Number: " + availableSeats[result]);
        } else {
            System.out.println("Seat not available.");
        }
    }
}
