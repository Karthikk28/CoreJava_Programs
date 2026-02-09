package BankClasses;

public class Main {
    public static void main(String[] args) {
        Branch branch1 = new Branch(101, 15);
        Account acc1 = new Account(1001, 5000);
        Account acc2 = new Account(1002, 10000);

        branch1.processDeposit(acc1, 2000);
        branch1.processWithdrawal(acc2, 3000);

        branch1.showBranchStatus();

        System.out.println("\nBank Analytics:");
        System.out.println("Total Deposits: ₹" + Bank.totalDeposits);
        System.out.println("Total Withdrawals: ₹" + Bank.totalWithdrawals);
        System.out.println("Total Accounts: " + Bank.totalAccounts);
        System.out.println("Interest Rate: " + Bank.interestRate * 100 + "%");
    }
}
