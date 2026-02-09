package LibraryManagementSystem;
import java.time.LocalDate;

public class Book {
    int id;
    String title;
    String author;
    int copies;
    int available;

    String issuedTo = null;
    LocalDate dueDate = null;

    public Book(int id, String title, String author, int copies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.copies = copies;
        this.available = copies;
    }

    public boolean issue(String user, int days) {
        if (available > 0) {
            available--;
            issuedTo = user;
            dueDate = LocalDate.now().plusDays(days);
            return true;
        }
        return false;
    }

    public void returned() {
        if (available < copies) {
            available++;
        }
        issuedTo = null;
        dueDate = null;
    }

    public String toString() {
        String status = (issuedTo == null)
                ? "Available"
                : "Issued to " + issuedTo + " | Due: " + dueDate;

        return "[" + id + "] " + title + " by " + author +
               " (" + status + ")";
    }
}
