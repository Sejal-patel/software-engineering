public abstract class Book implements ILendable {

    String isbn;
    String title;
    String author;
    boolean isAvailable;

    public Book() {
        isAvailable = true;
    }

    public Book(String isbn, String title, String author) {
        this();
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public Book(Book otherBook) {
        this.isbn = otherBook.isbn;
        this.title = otherBook.title;
        this.author = otherBook.author;
        this.isAvailable = otherBook.isAvailable;
    }

    @Override
    public boolean isAvailable() {
        return isAvailable;
    }

    @Override
    public boolean lend(User user) {
        if (isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }

    @Override
    public void returnBook(User user) {
        isAvailable = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }


    public abstract void displayBookDetails();

    public abstract BookType getBookType();

    
}
