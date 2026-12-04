import java.util.Arrays;

/*
 * Scenario: Custom Hash Function for Library Books
 *
 * A library wants to store book IDs using a custom hash function.
 *
 * Requirements:
 * 1. Create a hash table of size 10.
 * 2. Calculate index using key % 10.
 * 3. Insert book IDs into the calculated positions.
 * 4. Handle collisions using linear probing.
 * 5. Display the final hash table.
 *
 * Hash Function:
 * h(key) = key % 10
 */

public class LibraryHashingSystem {

    static final int SIZE = 10;

    static int[] hashTable = new int[SIZE];

    // Custom hash function.
    static int hashFunction(int key) {
        return key % SIZE;
    }

    // Insert key using linear probing.
    static void insert(int key) {

        int index = hashFunction(key);

        int originalIndex = index;

        // Search for the next empty position if collision occurs.
        while (hashTable[index] != -1) {

            index = (index + 1) % SIZE;

            // Check whether the hash table is full.
            if (index == originalIndex) {
                System.out.println("Hash table is full!");
                return;
            }
        }

        hashTable[index] = key;

        System.out.println("Book ID " + key
                + " inserted at index " + index);
    }

    public static void main(String[] args) {

        Arrays.fill(hashTable, -1);

        int[] bookIds = {101, 112, 123, 134, 145};

        for (int id : bookIds) {
            insert(id);
        }

        System.out.println("\nFinal Hash Table:");

        for (int i = 0; i < SIZE; i++) {

            System.out.println("Index " + i + " : " + hashTable[i]);
        }
    }
}