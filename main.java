import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== LIBRARY LENDING SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Register Borrower");
            System.out.println("3. Display Books");
            System.out.println("4. Display Borrowers");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Search Book");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Total Copies: ");
                    int copies = sc.nextInt();

                    if (copies <= 0) {
                        System.out.println("Copies must be greater than zero!");
                        break;
                    }

                    Book book = new Book(bookId, title, author, copies);
                    library.addBook(book);
                    break;

                case 2:
                    System.out.print("Enter Borrower ID: ");
                    int borrowerId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Borrower Name: ");
                    String name = sc.nextLine();

                    Borrower borrower = new Borrower(borrowerId, name);
                    library.registerBorrower(borrower);
                    break;

                case 3:
                    library.displayBooks();
                    break;

                case 4:
                    library.displayBorrowers();
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int issueBookId = sc.nextInt();

                    System.out.print("Enter Borrower ID: ");
                    int issueBorrowerId = sc.nextInt();

                    library.issueBook(issueBookId, issueBorrowerId);
                    break;

                case 6:
                    System.out.print("Enter Book ID: ");
                    int returnBookId = sc.nextInt();

                    System.out.print("Enter Borrower ID: ");
                    int returnBorrowerId = sc.nextInt();

                    library.returnBook(returnBookId, returnBorrowerId);
                    break;

                case 7:
                    System.out.print("Enter Book ID to search: ");
                    int searchId = sc.nextInt();

                    Book foundBook = library.searchBook(searchId);

                    if (foundBook != null) {
                        System.out.println("Book Found!");
                        System.out.println("Title: " + foundBook.getTitle());
                        System.out.println("Author: " + foundBook.getAuthor());
                        System.out.println("Available Copies: " + foundBook.getAvailableCopies());
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 8:
                    System.out.println("Thank you for using Library Lending System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}