package LibraryManagementSystem;
import java.util.*;
import java.time.LocalDate;

public class Library {
    private static Library instance;
    private Map<Integer, Book> books = new HashMap<>();
    private int nextId = 1;

    private Library() {}

    public static Library getInstance() {
        if (instance == null)
            instance = new Library();
        return instance;
    }

    public Book addBook(String title, String author, int copies) {
        Book b = new Book(nextId++, title, author, copies);
        books.put(b.id, b);
        return b;
    }

    public boolean issueBook(int id, String user, int days) {
        Book b = books.get(id);
        return (b != null && b.issue(user, days));
    }

    public boolean returnBook(int id) {
        Book b = books.get(id);
        if (b != null) {
            b.returned();
            return true;
        }
        return false;
    }

    public void listBooks() {
        for (Book b : books.values()) {
            System.out.println(b);
        }
    }

    public void listOverdue() {
        LocalDate today = LocalDate.now();
        boolean found = false;

        for (Book b : books.values()) {
            if (b.dueDate != null && b.dueDate.isBefore(today)) {
                System.out.println("OVERDUE: " + b.title +
                        " (Issued to: " + b.issuedTo +
                        ", Due: " + b.dueDate + ")");
                found = true;
            }
        }

        if (!found) System.out.println("No overdue books.");
    }
}
