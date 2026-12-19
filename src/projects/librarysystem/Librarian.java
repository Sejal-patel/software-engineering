public class Librarian extends User{
    private String employeeNumber;

    public Librarian(String name, String contactInfo, String employeeNumber) {
        super(name, contactInfo);
        this.employeeNumber = employeeNumber;
    }

    @Override
    public void displayDashboard() {
        System.out.println("Librarian Dashboard");
        System.out.println("Employee ID: " + employeeNumber);
    }
    
    @Override
    public boolean canBorrowBooks() {
        return true;
    }

    void addNewBook(Book book) {
        // Implementation for adding a new book to the library system
    }

    void removeBook(Book book) {
        // Implementation for removing a book from the library system
    }
    
}
