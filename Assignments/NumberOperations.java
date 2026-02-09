package Assignments;

import java.util.Scanner;

public class NumberOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opCount = 0, choice, num=0;
        do {
            System.out.println("1.Check Prime 2.Armstrong 3.Palindrome 4.Perfect Number 5.Exit");
            choice = sc.nextInt();
            if (choice != 5) {
                opCount++;
                System.out.print("Enter number: "); num = sc.nextInt();
            }
            switch (choice) {
                case 1:
                    boolean isPrime = true;
                    if(num < 2) isPrime = false;
                    for(int i = 2; i <= num/2; i++)
                        if(num%i == 0) isPrime = false;
                    System.out.println(isPrime ? "Prime" : "Not Prime");
                    break;
                case 2:
                    int sum = 0, temp = num;
                    while(temp > 0) {
                        int d = temp%10;
                        sum += d*d*d; temp /= 10;
                    }
                    System.out.println(sum == num ? "Armstrong" : "Not Armstrong");
                    break;
                case 3:
                    int rev = 0, temp2 = num;
                    while(temp2 > 0) {
                        rev = rev*10 + temp2%10; temp2 /= 10;
                    }
                    System.out.println(rev == num ? "Palindrome" : "Not Palindrome");
                    break;
                case 4:
                    int sum2 = 0;
                    for(int i=1;i<num;i++)
                        if(num%i==0) sum2 += i;
                    System.out.println(sum2==num ? "Perfect" : "Not Perfect");
                    break;
            }
        } while (choice != 5);
        System.out.println("Total operations performed: " + opCount);
    }
}

