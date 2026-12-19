public class NovelBook extends Book {
    
    private String genre;
    
    public NovelBook(String isbn, String title, String author, String genre) {
        super(isbn, title, author);
        this.genre = genre;
    }

    public NovelBook(NovelBook otherNovelBook) {
        super(otherNovelBook);
        this.genre = otherNovelBook.genre;
    }

    @Override
    public BookType getBookType() {
        return BookType.NOVEL_BOOK;
    }

    @Override
    public void displayBookDetails() {
        System.out.println("ISBN: " + getIsbn() + "\n" + "Title: " + getTitle() + "\n" + "Author: " + getAuthor());
        System.out.println("Genre: " + genre + "\n" + "Available: " + isAvailable());
    }
}
