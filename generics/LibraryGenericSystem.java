
/*
 * Scenario: Library Book Record Management
 *
 * Create a generic class with two type parameters:
 * K for book ID and V for book title.
 */

class BookRecord<K, V> {

    private K bookId;
    private V bookTitle;

    BookRecord(K bookId, V bookTitle) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
    }

    void displayBook() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Book Title: " + bookTitle);
        System.out.println();
    }
}

public class LibraryGenericSystem {

    public static void main(String[] args) {

        BookRecord<Integer, String> book1 =
                new BookRecord<>(101, "Java Programming");

        BookRecord<String, String> book2 =
                new BookRecord<>("BK102", "Data Structures");

        book1.displayBook();
        book2.displayBook();
    }
}
