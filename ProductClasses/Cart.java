package ProductClasses;

import java.util.*;

public class Cart {
    List<Product> items;
    static List<String> globalDiscountDays = Arrays.asList("Friday", "Sunday");

    public Cart() {
        items = new ArrayList<>();
    }

    public void addItem(Product p) {
        items.add(p);
        System.out.println(p.name + " added to cart.");
    }

    public void removeItem(int productId) {
        items.removeIf(p -> p.id == productId);
        System.out.println("Product removed from cart.");
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : items) {
        	double tax = 0.0;

        	switch (p.category.toLowerCase()) {
        	    case "electronics":
        	        tax = p.price * 0.18;
        	        break;
        	    case "clothing":
        	        tax = p.price * 0.05;
        	        break;
        	    case "food":
        	        tax = 0.0;
        	        break;
        	    default:
        	        tax = 0.0;
        	        break;
        	}

            total += p.price + tax;
        }
        return total;
    }

    public static boolean isGlobalDiscountDay(String day) {
        return globalDiscountDays.contains(day);
    }
}
