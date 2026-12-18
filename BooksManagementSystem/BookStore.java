import java.util.Objects;

// Book class representing individual book records
class Book {
    // Member variables
    private int bookId;
    private String title;
    private String author;
    private double price;

    // Static member to maintain the total number of books created
    private static int totalBooks = 0;

    // Constructor to initialize book details
    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++; // Increment static counter whenever a new Book object is instantiated
    }

    // Method to display book information
    public void displayBook() {
        System.out.println("----------------------------------------");
        System.out.println("Book ID : " + bookId);
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : Rs. " + price);
        System.out.println("----------------------------------------");
    }

    // Overloaded search method 1: Search by Book ID
    public boolean search(int id) {
        return this.bookId == id;
    }

    // Overloaded search method 2: Search by Title (case-insensitive)
    public boolean search(String title) {
        return this.title.equalsIgnoreCase(title);
    }

    // Method that accepts another Book object and returns the costlier book
    public Book getCostlierBook(Book otherBook) {
        if (this.price >= otherBook.price) {
            return this;
        } else {
            return otherBook;
        }
    }

    // Static getter for total number of books created
    public static int getTotalBooks() {
        return totalBooks;
    }

    // Getters for display helper
    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }
}

// Main class to demonstrate all operations
public class BookStore {
    public static void main(String[] args) {
        // Creating multiple Book objects
        Book b1 = new Book(101, "The C Programming Language", "Kernighan & Ritchie", 450.0);
        Book b2 = new Book(102, "Java: The Complete Reference", "Herbert Schildt", 850.50);
        Book b3 = new Book(103, "Clean Code", "Robert C. Martin", 620.0);

        System.out.println("=== ALL BOOK DETAILS ===");
        b1.displayBook();
        b2.displayBook();
        b3.displayBook();

        // 1. Static Member Demonstration
        System.out.println("Total Books Created: " + Book.getTotalBooks());
        System.out.println();

        // 2. Overloaded Search Demonstration
        System.out.println("=== SEARCH DEMONSTRATION ===");

        // Search by Book ID
        int searchId = 102;
        System.out.println("Searching for Book ID " + searchId + "...");
        if (b2.search(searchId)) {
            System.out.println("Match Found:");
            b2.displayBook();
        } else {
            System.out.println("Book with ID " + searchId + " not found.");
        }

        // Search by Title
        String searchTitle = "Clean Code";
        System.out.println("Searching for Title \"" + searchTitle + "\"...");
        if (b3.search(searchTitle)) {
            System.out.println("Match Found:");
            b3.displayBook();
        } else {
            System.out.println("Book with title \"" + searchTitle + "\" not found.");
        }

        // 3. Object Comparison Demonstration (Costlier Book)
        System.out.println("=== COSTLIER BOOK COMPARISON ===");
        System.out.println("Comparing \"" + b1.getTitle() + "\" (Rs. " + b1.getPrice() +
                ") and \"" + b2.getTitle() + "\" (Rs. " + b2.getPrice() + ")");

        Book costlier = b1.getCostlierBook(b2);
        System.out.println("\nThe costlier book is:");
        costlier.displayBook();
    }
}