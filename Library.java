
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Borrower> borrowers;

    // Constructor
    public Library() {
        books = new ArrayList<>();
        borrowers = new ArrayList<>();
    }

    // Add Book
    public void addBook(Book book) {

        if (searchBook(book.getBookId()) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Register Borrower
    public void registerBorrower(Borrower borrower) {

        if (searchBorrower(borrower.getBorrowerId()) != null) {
            System.out.println("Borrower ID already exists!");
            return;
        }

        borrowers.add(borrower);
        System.out.println("Borrower registered successfully!");
    }

    // Search Book
    public Book searchBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    // Search Borrower
    public Borrower searchBorrower(int borrowerId) {

        for (Borrower borrower : borrowers) {

            if (borrower.getBorrowerId() == borrowerId) {
                return borrower;
            }
        }

        return null;
    }

    // Issue Book
    public void issueBook(int bookId, int borrowerId) {

        Book book = searchBook(bookId);
        Borrower borrower = searchBorrower(borrowerId);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (borrower == null) {
            System.out.println("Borrower not found!");
        }
        else if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available!");
        }
        else if (borrower.getBorrowedBooks().contains(bookId)) {
            System.out.println("Book already borrowed by this borrower!");
        }
        else {
            book.issueCopy();
            borrower.borrowBook(bookId);

            System.out.println("Book issued successfully!");
        }
    }

    // Return Book
    public void returnBook(int bookId, int borrowerId) {

        Book book = searchBook(bookId);
        Borrower borrower = searchBorrower(borrowerId);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (borrower == null) {
            System.out.println("Borrower not found!");
        }
        else if (!borrower.getBorrowedBooks().contains(bookId)) {
            System.out.println("This borrower has not borrowed this book!");
        }
        else {
            book.returnCopy();
            borrower.returnBook(bookId);

            System.out.println("Book returned successfully!");
        }
    }

    // Display All Books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        for (Book book : books) {

            System.out.println("Book ID: " + book.getBookId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Available Copies: " + book.getAvailableCopies());

            System.out.println("------------------------");
        }
    }

    // Display All Borrowers
    public void displayBorrowers() {

        if (borrowers.isEmpty()) {
            System.out.println("No borrowers registered!");
            return;
        }

        for (Borrower borrower : borrowers) {

            System.out.println("Borrower ID: " + borrower.getBorrowerId());
            System.out.println("Name: " + borrower.getName());
            System.out.println("Borrowed Books: " + borrower.getBorrowedBooks());

            System.out.println("------------------------");
        }
    }
}