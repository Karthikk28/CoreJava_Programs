package Encapsulation;

import java.util.*;


class Product {
    int id;
    String name;
    double price;
    double discount;
    
    public Product(int id, String name) {
        this.id = id;
        this.name = name;
        this.price = 0;
        this.discount = 0;
    }

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = 0;
    }

    public Product(int id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', price=" + price + ", discount=" + discount + "}";
    }
}

public class Products {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (i <= 30) {
                products.add(new Product(i, "Product" + i));
            } else if (i <= 60) {
                products.add(new Product(i, "Product" + i, i * 10));
            } else {
                products.add(new Product(i, "Product" + i, i * 10, i * 0.5));
            }
        }

        for (Product p : products) {
            System.out.println(p);
        }
    }
}
