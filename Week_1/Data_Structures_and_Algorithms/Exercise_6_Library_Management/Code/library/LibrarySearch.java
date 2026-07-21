package library;

public class LibrarySearch {

    public static Book searchBook(Book[] books, int id) {

        for (Book book : books) {

            if (book.getBookId() == id) {

                return book;

            }

        }

        return null;

    }

}