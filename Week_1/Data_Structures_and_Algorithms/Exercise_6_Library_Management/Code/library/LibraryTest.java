package library;

public class LibraryTest {

    public static void main(String[] args) {

        Book[] books = {

                new Book(101, "Java Programming", "James Gosling"),

                new Book(102, "Data Structures", "Mark Allen"),

                new Book(103, "Database Systems", "Elmasri"),

                new Book(104, "Operating Systems", "Galvin")

        };

        Book result = LibrarySearch.searchBook(books, 103);

        if (result != null) {

            System.out.println("Book Found");

            result.display();

        } else {

            System.out.println("Book Not Found");

        }

    }

}