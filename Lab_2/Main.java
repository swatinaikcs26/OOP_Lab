class Book {
    int bookId;
    String title;
    String author;
    double price;

    static int count = 0;

    // Constructor
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        count++;
    }

    // Display book information
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    // Search by Book ID
    void search(int id) {
        if (bookId == id)
            System.out.println("Book found: " + title);
        else
            System.out.println("Book not found");
    }

    // Search by Title
    void search(String name) {
        if (title.equalsIgnoreCase(name))
            System.out.println("Book found: " + title);
        else
            System.out.println("Book not found");
    }

    // Compare two books and return costlier book
    Book costlier(Book b) {
        if (price > b.price)
            return this;
        else
            return b;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 700);
        Book b3 = new Book(103, "C Programming", "Dennis", 400);

        System.out.println("Book Details:");
        b1.display();

        System.out.println("\nSearch by Book ID:");
        b1.search(101);

        System.out.println("\nSearch by Title:");
        b2.search("Python");

        System.out.println("\nCostlier Book:");
        Book expensive = b1.costlier(b2);
        expensive.display();

        System.out.println("\nTotal Number of Books: " + Book.count);
    }
}