package Constructors;

import java.util.*;

class Customer {
    String name;
    long customerId;

    static HashSet<Long> usedIds = new HashSet<>();
    static Random rand = new Random();

    Customer(String name) {
        this.name = name;
        this.customerId = generateUniqueId();
        System.out.println("Customer Created: " + name + " ID: " + customerId);
    }

    private long generateUniqueId() {
        long id;
        do {
            id = 1000 + rand.nextInt(10000);
        } while (usedIds.contains(id)); 
        usedIds.add(id);
        return id;
    }

    void displayInfo() {
        System.out.println("Customer Name: " + name + "  Customer ID: " + customerId);
    }
}

public class AutoGenerateID {
    public static void main(String[] args) {
     
        Customer c1 = new Customer("Karthik");
        Customer c2 = new Customer("Lokesh");
        Customer c3 = new Customer("Kiran");
        Customer c4 = new Customer("Krishna");
        Customer c5 = new Customer("Rajesh");

        System.out.println("--- Customer List ---");
        c1.displayInfo();
        c2.displayInfo();
        c3.displayInfo();
        c4.displayInfo();
        c5.displayInfo();
    }
}
