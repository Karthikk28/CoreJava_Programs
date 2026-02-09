package ProductClasses;

public class Main {
    public static void main(String[] args) {
        User user = new User(1, "Ravi");

        user.cart.addItem(new Product(101, "Laptop", 60000, "Electronics"));
        user.cart.addItem(new Product(102, "T-Shirt", 500, "Clothing"));
        user.cart.addItem(new Product(103, "Bread", 50, "Food"));

        Payment payment = new CreditCardPayment();
        Order order = new Order(user, "SAVE15", "Friday");
        order.processOrder(payment);
    }
}

