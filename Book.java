public class Book {

    private int bookId;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;

    // Constructor
    public Book(int bookId, String title, String author, int totalCopies) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    // Getters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    // Issue a book
    public void issueCopy() {
        availableCopies--;
    }

    // Return a book
    public void returnCopy() {
        availableCopies++;
    }
}