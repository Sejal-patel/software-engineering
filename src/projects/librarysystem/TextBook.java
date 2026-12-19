public class TextBook extends Book {

    private String subject;
    private int edition;
    
    public TextBook(String isbn, String title, String author, String subject, int edition) {
        super(isbn, title, author);
        this.subject = subject;
        this.edition = edition;
    }
    
    public TextBook(TextBook otherTextBook) {
        super(otherTextBook);
        this.subject = otherTextBook.subject;
        this.edition = otherTextBook.edition;
    }

    @Override
    public BookType getBookType() {
        return BookType.TEXT_BOOK;
    }

    @Override
    public void displayBookDetails() {
        System.out.println("ISBN: " + getIsbn() +"\n" + "Title: " + getTitle() + "\n" + "Author: " + getAuthor());
        System.out.println("Subject: " + subject + "\n" + "Edition: " + edition);
    }
}
