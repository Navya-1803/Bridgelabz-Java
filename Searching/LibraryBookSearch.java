/*
 * Scenario: Library Book Search System
 *
 * A library maintains book identification numbers.
 * The librarian wants to search for a particular book.
 *
 * Requirements:
 * 1. Store book IDs in an unsorted array.
 * 2. Search for a given book ID using Linear Search.
 * 3. Compare the target with each array element.
 * 4. Return the index if the book is found.
 * 5. Otherwise, return -1.
 *
 * Algorithm:
 * 1. Start from the first element.
 * 2. Compare each element with the target.
 * 3. If matched, return the index.
 * 4. Otherwise, continue searching.
 * 5. If the array ends, return -1.
 */

public class LibraryBookSearch {

    static int linearSearch(int[] bookIds, int target) {

        for (int i = 0; i < bookIds.length; i++) {

            // Check whether the current ID matches the target.
            if (bookIds[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] bookIds = {105, 120, 115, 130, 140, 125};

        int target = 130;

        int result = linearSearch(bookIds, target);

        if (result != -1) {
            System.out.println("Book found at index: " + result);
            System.out.println("Book Position: " + (result + 1));
        } else {
            System.out.println("Book not found.");
        }
    }
}