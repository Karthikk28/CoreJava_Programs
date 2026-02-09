package BankClasses;

public class Branch {
    private int branchId;
    private double branchBalance;
    private int branchEmployees;

    public Branch(int branchId, int employees) {
        this.branchId = branchId;
        this.branchEmployees = employees;
        this.branchBalance = 0;
    }

    public void processDeposit(Account account, double amount) {
        account.deposit(amount);
        branchBalance += amount;
    }

    public void processWithdrawal(Account account, double amount) {
        account.withdraw(amount);
        branchBalance -= amount;
    }

    public void showBranchStatus() {
        System.out.println("Branch ID: " + branchId);
        System.out.println("Branch Balance: ₹" + branchBalance);
        System.out.println("Employees: " + branchEmployees);
    }
}

