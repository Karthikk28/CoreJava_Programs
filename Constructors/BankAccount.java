package Constructors;

class Bank {
 
    static int nextAccountNumber = 1000;
    int accountNumber;
    String holderName;
    double balance;

    Bank(String holderName, double balance) {
        this.accountNumber = ++nextAccountNumber;
        this.holderName = holderName;
        this.balance = balance;
        System.out.println("Account created for " + holderName + " with Account No: " + accountNumber);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited " + amount + " into Account No: " + accountNumber);
        } else {
            System.out.println("Invalid");
        }
    }

    void displayAccountInfo() {
        System.out.println("--- Account Information ---");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Balance        : ₹" + balance);
    }
}

public class BankAccount {
    public static void main(String[] args) {
        // By using Object to Creating multiple accounts
        Bank acc1 = new Bank("Karthik", 5000);
        Bank acc2 = new Bank("Lokesh", 7000);
        Bank acc3 = new Bank("Kiran", 10000);
        Bank acc4 = new Bank("Krishna", 20000);
        Bank acc5 = new Bank("Thanuj", 30000);
        acc1.deposit(2000);
        acc3.deposit(1500);

        acc1.displayAccountInfo();
        acc2.displayAccountInfo();
        acc3.displayAccountInfo();
        acc4.displayAccountInfo();
        acc5.displayAccountInfo();
    }
}

