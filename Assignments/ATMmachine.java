package Assignments;

import java.util.Scanner;

public class ATMmachine {
  public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
  int pin = 1234, attempts = 0;
  double balance = 0;
  boolean exit = false;

  while (attempts < 3) {
      System.out.print("Enter PIN: ");
      int enteredPin = sc.nextInt();

   if (enteredPin == pin){
   while(!exit) {
       System.out.println("\n--- ATM Menu ---");
       System.out.println("1. Withdraw\n2. Deposit\n3. Check Balance\n4. Mini Statement\n5. Exit");
       System.out.print("Choose option: ");
   int choice = sc.nextInt();
   switch (choice) {
   case 1:
       System.out.print("Enter amount to withdraw: ");
       double w = sc.nextDouble();
       if (w <= balance) {
          balance -= w;
       System.out.println("Withdraw successful. Remaining balance: ₹" + balance);
       } else {
       System.out.println("Insufficient balance!");
       }
            break;
    case 2:
       System.out.print("Enter amount to deposit: ");
        double d = sc.nextDouble();
           balance += d;
       System.out.println("Deposit successful. New balance: ₹" + balance);
             break;
    case 3:
       System.out.println("Current Balance: ₹" + balance);
             break;
    case 4:
       System.out.println("Mini Statement: Available Balance = ₹" + balance);
             break;
    case 5:
       System.out.println("Thank you for using our ATM!");
             exit = true;
             break;
    default:
       System.out.println("Invalid choice!");
         }
        }
             break;
        } else {
                attempts++;
                System.out.println("Incorrect PIN! Attempts left: " + (3 - attempts));
            }
        }

        if (attempts == 3)
            System.out.println("Card Blocked. Try again later.");
        sc.close();
    }
}
