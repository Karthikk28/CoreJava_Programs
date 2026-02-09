package BankClasses;

public class Account {
    private int accountId;
    private double balance;

    public Account(int accountId, double initialBalance) {
        this.accountId = accountId;
        this.balance = initialBalance;
        Bank.incrementAccounts();
    }

    public void deposit(double amount) {
        balance += amount;
        Bank.updateDeposit(amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            Bank.updateWithdrawal(amount);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountId() {
        return accountId;
    }
}

