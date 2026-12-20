import java.util.ArrayList;

public class Borrower {

    private int borrowerId;
    private String name;
    private ArrayList<Integer> borrowedBooks;

    // Constructor
    public Borrower(int borrowerId, String name) {

        this.borrowerId = borrowerId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getters
    public int getBorrowerId() {
        return borrowerId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Integer> getBorrowedBooks() {
        return borrowedBooks;
    }

    // Borrow a book
    public void borrowBook(int bookId) {
        borrowedBooks.add(bookId);
    }

    // Return a book
    public void returnBook(int bookId) {
        borrowedBooks.remove(Integer.valueOf(bookId));
    }
}