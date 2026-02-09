package Encapsulation;

import java.util.Scanner;

public class StudentBooks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter student name: ");
            String studentName = sc.nextLine();

            if (studentName.equalsIgnoreCase("exit")) {
                System.out.println("Exiting system");
                break;
            }

            System.out.print("Enter number of books issued: ");
            int bookCount = Integer.parseInt(sc.nextLine());

            for (int i = 1; i <= bookCount; i++) {
                System.out.print("Enter book name" + i + ": ");
                String bookName = sc.nextLine();

                System.out.print("Enter number of late days for '" + bookName + "': ");
                int lateDays = Integer.parseInt(sc.nextLine());

                if (lateDays <= 5) {
                    System.out.println("No fine for " + bookName);
                } else if (lateDays <= 10) {
                    int fine = lateDays * 5;
                    System.out.println("Fine for " + bookName + ": ₹" + fine);
                } else if (lateDays <= 20) {
                    int fine = lateDays * 10;
                    System.out.println("Fine for " + bookName + ": ₹" + fine);
                } else {
                    System.out.println("Account blocked due to delay on " + bookName);
                }
            }
        }

        sc.close();
    }
}

