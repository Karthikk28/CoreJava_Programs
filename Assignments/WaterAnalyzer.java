package Assignments;
import java.util.Scanner;

public class WaterAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double dailyLiters, monthlyLiters, totalBill = 0;
        int days = 30;
        double totalUsage = 0;
        for (int i = 1; i <= days; i++) {
            System.out.print("Enter water used for day " + i + " (in liters): ");
            dailyLiters = sc.nextDouble();
            totalUsage += dailyLiters;
        }
        if (totalUsage <= 100 * days) {
            totalBill = totalUsage * 1;
        } else if (totalUsage <= 500 * days) {
            totalBill = totalUsage * 2;
        } else {
            totalBill = totalUsage * 5;
        }
        System.out.println("----- Monthly Water Bill -----");
        System.out.println("Total water used: " + totalUsage + " Liters");
        System.out.println("Total bill amount: ₹" + totalBill);

        double avgDaily = totalUsage / days;
        System.out.println("Average Daily Usage: " + avgDaily + " L/day");

        if (avgDaily <= 100) {
            System.out.println("Rating: Efficient");
        } else if (avgDaily <= 500) {
            System.out.println("Rating: Average ");
        } else {
            System.out.println("Rating: Excessive");
        }

        sc.close();
    }
}
