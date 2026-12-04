
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LibraryManagementTest {

    @Test
    void testAddBook() {

        LibraryManagement library = new LibraryManagement();

        library.addBook("Java Programming");

        assertTrue(library.isAvailable("Java Programming"));
    }

    @Test
    void testBorrowBook() {

        LibraryManagement library = new LibraryManagement();

        library.addBook("Java Programming");
        library.borrowBook("Java Programming");

        assertFalse(library.isAvailable("Java Programming"));
    }

    @Test
    void testReturnBook() {

        LibraryManagement library = new LibraryManagement();

        library.addBook("Java Programming");
        library.borrowBook("Java Programming");
        library.returnBook("Java Programming");

        assertTrue(library.isAvailable("Java Programming"));
    }

    @Test
    void testBorrowAlreadyBorrowedBook() {

        LibraryManagement library = new LibraryManagement();

        library.addBook("Java Programming");
        library.borrowBook("Java Programming");

        assertThrows(
                IllegalStateException.class,
                () -> library.borrowBook("Java Programming")
        );
    }

    @Test
    void testReturnAvailableBook() {

        LibraryManagement library = new LibraryManagement();

        library.addBook("Java Programming");

        assertThrows(
                IllegalStateException.class,
                () -> library.returnBook("Java Programming")
        );
    }

    @Test
    void testBorrowNonExistingBook() {

        LibraryManagement library = new LibraryManagement();

        assertThrows(
                IllegalArgumentException.class,
                () -> library.borrowBook("Python Programming")
        );
    }
}
