package BankClasses;

public class Bank {
    public static double totalDeposits = 0;
    public static double totalWithdrawals = 0;
    public static int totalAccounts = 0;
    public static double interestRate = 0.05;

    public static void updateDeposit(double amount) {
        totalDeposits += amount;
    }

    public static void updateWithdrawal(double amount) {
        totalWithdrawals += amount;
    }

    public static void incrementAccounts() {
        totalAccounts++;
    }
}

