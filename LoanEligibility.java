import java.util.Scanner;
public class LoanEligibility {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter age: ");
	        int age = sc.nextInt();
	        if (age >= 21) {
	            System.out.print("Enter annual income:");
	            double income = sc.nextDouble();
	            if (income >= 300000) {
	                System.out.print("Enter credit score: ");
	                int score = sc.nextInt();
	                if (score >= 700) {
	                    System.out.println("Eligible for loan");
	                } else {
	                    System.out.println("Not eligible: Low credit score");
	                }
	            } else {
	                System.out.println("Not eligible: Low income");
	            }
	        } else {
	            System.out.println("Not eligible: Underage");
	        }
	       
	    }
	}


