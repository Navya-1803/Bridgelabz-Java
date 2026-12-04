
package TDD;

import java.util.*;

public class LibraryManagement {

    private final Map<String, Boolean> books =
            new HashMap<>();

    public void addBook(String bookName) {

        if (bookName == null || bookName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Book name cannot be empty");
        }

        if (books.containsKey(bookName)) {
            throw new IllegalArgumentException(
                    "Book already exists");
        }

        books.put(bookName, true);
    }

    public void borrowBook(String bookName) {

        if (!books.containsKey(bookName)) {
            throw new IllegalArgumentException(
                    "Book does not exist");
        }

        if (!books.get(bookName)) {
            throw new IllegalStateException(
                    "Book is already borrowed");
        }

        books.put(bookName, false);
    }

    public void returnBook(String bookName) {

        if (!books.containsKey(bookName)) {
            throw new IllegalArgumentException(
                    "Book does not exist");
        }

        if (books.get(bookName)) {
            throw new IllegalStateException(
                    "Book was not borrowed");
        }

        books.put(bookName, true);
    }

    public boolean isAvailable(String bookName) {

        if (!books.containsKey(bookName)) {
            throw new IllegalArgumentException(
                    "Book does not exist");
        }

        return books.get(bookName);
    }
}
