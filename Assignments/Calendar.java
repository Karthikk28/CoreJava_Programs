package Assignments;
import java.util.Scanner;

public class Calendar {
 public static void main(String[] args) {
     int[] monthDays = {31,28,31,30,31,30,31,31,30,31,30,31};
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter date (dd mm yyyy): ");
     int d = sc.nextInt(), 
         m = sc.nextInt(), 
         y = sc.nextInt();
     boolean leap = ((y % 4 == 0 && y % 100 != 0) || (y % 400 == 0));
     if (leap && m == 2) monthDays[1] = 29;
     System.out.println("Days in month: " + monthDays[m - 1]);
     
     for(int i=1; i<=monthDays[m-1]; i++) {
         System.out.print(i + " ");
         if(i%7==0) System.out.println();
     }
 }
}
