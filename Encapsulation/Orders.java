package Encapsulation;
import java.util.Scanner;

public class Orders {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int orderCount = 0;

        outerLoop:
        while (true) {
            orderCount++;
            System.out.println("\n--- Order" + orderCount + " ---");
            double totalBill = 0;

            while (true) {
                System.out.print("Enter item type (Electronics/Clothing/Food)");
                String itemType = sc.nextLine().toLowerCase();

                if (itemType.equals("done")) break;

                if (!(itemType.equals("electronics") || itemType.equals("clothing") || itemType.equals("food"))) {
                    System.out.println("Invalid item type.");
                    continue;
                }

                System.out.print("Enter item price: ");
                double price;
                try {
                    price = Double.parseDouble(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price.");
                    continue;
                }

                double gstRate = 0.0;

                switch (itemType) {
                    case "electronics":
                        gstRate = 0.18;
                        break;
                    case "clothing":
                        gstRate = 0.05;
                        break;
                    case "food":
                        gstRate = 0.0;
                        break;
                    default:
                        gstRate = 0.0;
                        break;
                }


                double finalPrice = price + price * gstRate;
                totalBill += finalPrice;
                System.out.printf("Item added: ₹%.2f + GST ", price, finalPrice);
            }

            double discountRate = 0;
            if (totalBill > 10000) {
                discountRate = 0.15;
            } else if (totalBill > 5000) {
                discountRate = 0.10;
            }

            double discountAmount = totalBill * discountRate;
            double finalAmount = totalBill - discountAmount;

            System.out.println("\nInvoice Summary for Order" + orderCount);
            System.out.printf("Total before discount:", totalBill);
            System.out.printf("Discount applied:", discountAmount, discountRate * 100);
            System.out.printf("Final amount to pay:", finalAmount);

            System.out.print("\nDo you want to place another order? (yes/no/cancel): ");
            String nextOrder = sc.nextLine().toLowerCase();

            if (nextOrder.equals("cancel")) {
                System.out.println("Order cancelled. Exiting...");
                break outerLoop;
            } else if (!nextOrder.equals("yes")) {
                System.out.println("Thank you.");
                break;
            }
        }

        sc.close();
    }
}
