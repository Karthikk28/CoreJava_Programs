package Constructors;

import java.util.ArrayList;

class Book {
    int id;
    String title;
    String author;
    double price;

  
    Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

   
    Book(Book other) {
        this.id = other.id;
        this.title = other.title;
        this.author = other.author;
        this.price = other.price;
        System.out.println(title );
    }

    void displayBook() {
        System.out.println("Book ID: " + id + ", Title: " + title +
                           ", Author: " + author + ", Price: ₹" + price);
    }
}

class Member {
    int id;
    String name;
    String membershipType;

   
    Member(int id, String name, String membershipType) {
        this.id = id;
        this.name = name;
        this.membershipType = membershipType;
    }

    void displayMember() {
        System.out.println("Member ID: " + id + ", Name: " + name +
                           ", Membership: " + membershipType);
    }
}

class Library1 {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();

    Library1(ArrayList<Book> books, ArrayList<Member> members) {
        this.books = books;
        this.members = members;
    }

    void displaySummary() {
        System.out.println("===== Library Summary =====");
        System.out.println("Books in Library:");
        for (Book b : books) {
            b.displayBook();
        }

        System.out.println("Library Members:");
        for (Member m : members) {
            m.displayMember();
        }
    }
}

public class Library{
    public static void main(String[] args) {

        Book b1 = new Book(101, "Solo Leveling", "Chugong", 1299);
        Book b2 = new Book(102, "Mahabharata ", "Vedavyasa", 1699);
        Book b3 = new Book(103, "Naruto", "Masashi Kishimoto", 1350);
        Book b4 = new Book(104, "Attack on Titan", "Hajime Isayama", 1599);
        Book b5 = new Book(b2); 


        Member m1 = new Member(201, "Karthik", "Gold");
        Member m2 = new Member(202, "Lokesh", "Silver");
        Member m3 = new Member(203, "Krishna", "Platinum");

        ArrayList<Book> bookList = new ArrayList<>();
        bookList.add(b1);
        bookList.add(b2);
        bookList.add(b3);
        bookList.add(b4);
        bookList.add(b5);

        ArrayList<Member> memberList = new ArrayList<>();
        memberList.add(m1);
        memberList.add(m2);
        memberList.add(m3);

        Library1 library = new Library1(bookList, memberList);
        library.displaySummary();
    }
}

