package Assignments;

import java.util.Scanner;

public class PayrollCal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Role (1-Manager,2-Developer,3-Tester): ");
        int role = sc.nextInt();
        int base = 0;
        switch (role) {
            case 1: base = 80000;
            break;
            case 2: base = 50000;
            break;
            case 3: base = 30000;
            break;
        }
        System.out.print("Working days: "); 
        int days = sc.nextInt();
        System.out.print("Overtime hours: ");
        int overtime = sc.nextInt();
        System.out.print("Bonus: "); 
        int bonus = sc.nextInt();
        int salary = base + (days*500) + (overtime*200) + bonus;
        double tax = 0;
        if (salary <= 30000) tax = 0;
        else if (salary <= 60000) tax = salary*0.1;
        else if (salary <= 100000) tax = salary*0.2;
        else tax = salary*0.3;
        double net = salary - tax;
        System.out.println("----Salary Slip----");
        System.out.println("Gross Salary: " + salary);
        System.out.println("Tax: " + tax);
        System.out.println("Net Salary: " + net);
    }
}
