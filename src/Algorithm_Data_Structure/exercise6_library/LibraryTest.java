package Algorithm_Data_Structure.exercise6_library;

public class LibraryTest {

    public static void main(String[] args) {

        Book[] books = {

                new Book(101, "Java Programming", "James Gosling"),

                new Book(102, "Data Structures", "Mark Allen"),

                new Book(103, "Operating Systems", "Galvin"),

                new Book(104, "Computer Networks", "Andrew Tanenbaum"),

                new Book(105, "Database Systems", "Elmasri")

        };

        System.out.println("===== Linear Search =====\n");

        Book book1 = LibrarySearch.linearSearch(books, "Operating Systems");

        if (book1 != null)
            System.out.println(book1);
        else
            System.out.println("Book Not Found");

        System.out.println("===== Binary Search =====\n");

        Book book2 = LibrarySearch.binarySearch(books, "Java Programming");

        if (book2 != null)
            System.out.println(book2);
        else
            System.out.println("Book Not Found");

    }

}