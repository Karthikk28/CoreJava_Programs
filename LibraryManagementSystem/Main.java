package LibraryManagementSystem;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = Library.getInstance();

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. List Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. List Overdue Books");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                sc.nextLine();
                System.out.print("Title: ");
                String t = sc.nextLine();
                System.out.print("Author: ");
                String a = sc.nextLine();
                System.out.print("Copies: ");
                int c = sc.nextInt();
                lib.addBook(t, a, c);
            }

            else if (choice == 2) {
                lib.listBooks();
            }

            else if (choice == 3) {
                System.out.print("Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("User Name: ");
                String user = sc.nextLine();
                System.out.print("Days: ");
                int days = sc.nextInt();

                System.out.println(lib.issueBook(id, user, days)
                        ? "Book Issued!"
                        : "Not Available!");
            }

            else if (choice == 4) {
                System.out.print("Book ID: ");
                int id = sc.nextInt();
                System.out.println(lib.returnBook(id)
                        ? "Book Returned!"
                        : "Invalid ID");
            }

            else if (choice == 5) {
                lib.listOverdue();
            }

            else if (choice == 0) break;
        }
    }
}
