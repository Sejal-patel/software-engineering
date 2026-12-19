import java.util.ArrayList;
import java.util.List;

public class LibraryManagementSystem {
    
    private static List<Book> bookInventory;
    private static List<User> registeredUsers;

    public LibraryManagementSystem() {
        bookInventory = new java.util.ArrayList<>();
        registeredUsers = new java.util.ArrayList<>();
    }

    public static List<Book> searchBooks(String keyword) {
        List<Book> results = new ArrayList<>();
        for (Book book : bookInventory) {
            if (book.getTitle().contains(keyword) || book.getAuthor().contains(keyword)) {
                results.add(book);
            }
        }
        return results;
    }

    public static List<Book> searchBooks(BookType type) {
        List<Book> results = new ArrayList<>();
        for (Book book : bookInventory) {
            if (book.getBookType() == type) {
                results.add(book);
            }
        }
        return results;
    }

    public static List<Book> searchBooks(String keyword, BookType type) {
        List<Book> results = new ArrayList<>();
        for (Book book : bookInventory) {
            if (book.getBookType() == type
                    && (book.getTitle().contains(keyword) || book.getAuthor().contains(keyword))) {
                results.add(book);
            }
        }
        return results;
    }

    public boolean addBook(Book book) {
        if (bookInventory != null) {
            bookInventory.add(book);
            return true;
        }
        return false;
    }

    public boolean registerUser(User user) {
        if (registeredUsers != null) {
            registeredUsers.add(user);
            return true;
        }
        return false;
    }
    
}
