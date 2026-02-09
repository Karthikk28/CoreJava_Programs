package Constructors;

class Product {
    String name;
    double price;
    double discount;
    String category;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.discount = 0.0;
        this.category = "General";
        System.out.println("");
    }

    Product(String name, double price, double discount) {
        this.name = name;
        this.price = price;
        this.discount = discount;
        this.category = "General";
        System.out.println("");
    }

    Product(String name, double price, double discount, String category) {
        this.name = name;
        this.price = price;
        this.discount = discount;
        this.category = category;
        System.out.println("");
    }

    
    double getFinalPrice() {
        return price - (price * discount / 100);
    }


    void displayInfo() {
    	System.out.println("--------------------------------------");
        System.out.println("Product Name : " + name);
        System.out.println("Category     : " + category);
        System.out.println("Price        : ₹" + price);
        System.out.println("Discount     : " + discount + "%");
        System.out.println("Final Price  : ₹" + getFinalPrice());
    }
}

public class Products {
    public static void main(String[] args) {
        
        Product p1 = new Product("Earbuds", 80, 0,"Electronics" );
        Product p2 = new Product("Bluetooth Speaker", 1500, 10,"Electronics");
        Product p3 = new Product("iPhone 15", 79999, 5, "Electronics");
        Product p4 = new Product("Dinnerset", 499, 5, "Kitchen");

        System.out.println("\n=== Product Details ===");
        p1.displayInfo();
        p2.displayInfo();
        p3.displayInfo();
        p4.displayInfo();
    }
}
