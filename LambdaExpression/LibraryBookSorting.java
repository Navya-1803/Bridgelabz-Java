
import java.util.*;

/*
 * Scenario: Library Book Sorting
 *
 * Use Comparator with a lambda expression
 * to sort books according to publication year.
 */

class Book {

    String name;
    int year;

    Book(String name, int year) {
        this.name = name;
        this.year = year;
    }
}

public class LibraryBookSorting {

    public static void main(String[] args) {

        List<Book> books = new ArrayList<>();

        books.add(new Book("Java Programming", 2020));
        books.add(new Book("Python Basics", 2018));
        books.add(new Book("Data Structures", 2022));

        books.sort(
                (b1, b2) -> Integer.compare(b1.year, b2.year)
        );

        System.out.println("Books sorted by publication year:");

        for (Book book : books) {

            System.out.println(book.name + " - " + book.year);
        }
    }
}
