package Assignments;
import java.util.Scanner;


public class GradeChart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int countA = 0, countB = 0, countC = 0, countD = 0;

        System.out.println("Enter grades (A/B/C/D):");
        for (int i = 1; i <= n; i++) {
            System.out.print("Student " + i + ": ");
            char grade = Character.toUpperCase(sc.next().charAt(0));

            if (grade == 'A') 
            	countA++;
            else if (grade == 'B') 
            	countB++;
            else if (grade == 'C') 
            	countC++;
            else if (grade == 'D') 
            	countD++;
            else System.out.println("Invalid grade (Use A/B/C/D)");
        }

        System.out.println("--- Grade Bar ---");
        System.out.print("A: ");
        for (int i = 1; i <= countA; i++) 
        System.out.print("*");
        System.out.println();

        System.out.print("B: ");
        for (int i = 1; i <= countB; i++) 
        System.out.print("*");
        System.out.println();

        System.out.print("C: ");
        for (int i = 1; i <= countC; i++) 
        System.out.print("*");
        System.out.println();

        System.out.print("D: ");
        for (int i = 1; i <= countD; i++) 
        System.out.print("*");
        System.out.println();

      
        double perA = (countA * 100.0) / n;
        double perB = (countB * 100.0) / n;
        double perC = (countC * 100.0) / n;
        double perD = (countD * 100.0) / n;

        
        System.out.println("--- Grade Percentage ---");
        System.out.printf("A: %d students (%.2f%%)\n", countA, perA);
        System.out.printf("B: %d students (%.2f%%)\n", countB, perB);
        System.out.printf("C: %d students (%.2f%%)\n", countC, perC);
        System.out.printf("D: %d students (%.2f%%)\n", countD, perD);

        sc.close();
    }
}
