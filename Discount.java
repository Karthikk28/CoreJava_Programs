import java.util.Scanner;
public class Discount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter purchase amount: ₹");
        double amount = sc.nextDouble();
        double discount;
        if (amount > 5000) {
            discount = 0.20 * amount;
        } else if (amount >= 3000) {
            discount = 0.15 * amount;
        } else if (amount >= 1000) {
            discount = 0.10 * amount;
        } else {
            discount = 0;
        }
        System.out.printf("Discount = ", discount);
        System.out.printf("Final amount =", (amount - discount));
     
    }
}
