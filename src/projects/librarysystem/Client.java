public class Client {
    
    public static void main(String[] args) {

        // User user = new Member();
        // System.out.println(user);

        User user = new Member("Sejal Patel", "sejal.patel@example.com");

        User user1 = new Member("John Doe", "john.doe@example.com");

        System.out.println(user1 + " : " +user1.getName() + " - " + user1.getContactInfo());

        // User user2 = new Member(user1);
        // System.out.println(user2 + " :" + user2.getName() + " - " + user2.getContactInfo());
        User user2 = new Member("Emily Johnson", "emily.johnson@example.com");
        System.out.println(user2 + " :" + user2.getName() + " - " + user2.getContactInfo());

        User user3 = new Librarian("Jane Smith", "jane.smith@example.com", "001");
        System.out.println(user3 + " :" + user3.getName() + " - " + user3.getContactInfo());

        Book book = new TextBook("1234567890", "Java Programming", "Jane Doe", "Computer Science", 3);
        book.displayBookDetails();

        // Book book1 = new TextBook((TextBook) book);
        // book1.displayBookDetails();
        Book book1 = new TextBook("1122334455", "Advanced Java", "John Smith", "Computer Science", 4);
        book1.displayBookDetails();

        Book book2 = new NovelBook("0987654321", "Mystery Novel", "Alice Smith", "Mystery");
        book2.displayBookDetails();

        // Book book3 = new NovelBook((NovelBook) book2);
        // book3.displayBookDetails();
        Book book3 = new NovelBook("6677889900", "Another Mystery", "Bob Brown", "Mystery");
        book3.displayBookDetails();

        LibraryManagementSystem library = new LibraryManagementSystem();
        
        library.registerUser(user);
        library.registerUser(user1);
        library.registerUser(user2);
        library.registerUser(user3);

        library.addBook(book);
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);



        System.out.println("Library setup complete with books and users." + library);

        System.out.println("\n--- Text Books ---");
        for (Book b : LibraryManagementSystem.searchBooks(BookType.TEXT_BOOK)) {
            b.displayBookDetails();
        }

        System.out.println("\n--- Novel Books ---");
        for (Book b : LibraryManagementSystem.searchBooks(BookType.NOVEL_BOOK)) {
            b.displayBookDetails();
        }

        System.out.println("\n--- Novel Books matching 'Mystery' ---");
        for (Book b : LibraryManagementSystem.searchBooks("Mystery", BookType.NOVEL_BOOK)) {
            b.displayBookDetails();
        }
        
    }
}
