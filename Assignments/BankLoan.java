package Assignments;

import java.util.Scanner;

public class BankLoan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int applicants = 0, approved = 0, rejected = 0;
        String more = "y";
        while(more.equals("y")) {
            applicants++;
            System.out.print("Salary: ");
            int salary = sc.nextInt();
            System.out.print("Credit Score: ");
            int score = sc.nextInt();
            System.out.println("Loan type (1-Home/2-Personal/3-Car): ");
            int type = sc.nextInt();
            if(salary < 25000 || score < 650) {
                System.out.println("Loan Rejected");
                rejected++;
            } else {
                System.out.print("Loan amount: ");
                int amount = sc.nextInt();
                System.out.print("Years: ");
                int years = sc.nextInt();
                float rate = 0.1f; 
                float emi = (amount + (amount * rate * years))/ (years * 12);
                System.out.println("Loan Approved! EMI: " + emi);
                approved++;
            }
            System.out.print("Next applicant? (y/n): ");
            more = sc.next();
        }
        System.out.println("Total applicants: " + applicants + ", Approved: " + approved + ", Rejected: " + rejected);
    }
}

