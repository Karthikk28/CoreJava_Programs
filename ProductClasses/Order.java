package ProductClasses;

public class Order {
    User user;
    String promoCode;
    String dayOfWeek;

    public Order(User user, String promoCode, String dayOfWeek) {
        this.user = user;
        this.promoCode = promoCode;
        this.dayOfWeek = dayOfWeek;
    }

    public void processOrder(Payment paymentMode) {
        double total = user.cart.calculateTotal();

        if (promoCode.equalsIgnoreCase("SAVE10") && total > 5000) {
            total *= 0.90;
        } else if (promoCode.equalsIgnoreCase("SAVE15") && total > 10000) {
            total *= 0.85;
        }

        if (Cart.isGlobalDiscountDay(dayOfWeek)) {
            total *= 0.95;
            System.out.println("Global discount applied!");
        }

        System.out.printf("Final amount: ₹%.2f%n", total);
        paymentMode.pay(total);
    }
}

