import java.util.Scanner;
public class JobEligibility {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter qualification: ");
	        String qual = sc.next();
	        if (qual.equalsIgnoreCase("B.Tech")) {
	            System.out.print("Enter years of experience: ");
	            double exp = sc.nextDouble();
	            if (exp >= 2) {
	                System.out.println("Eligible");
	            } else {
	                System.out.println("Not enough experience");
	            }
	        } else {
	            System.out.println("Invalid qualification");
	        }
	       
	    }
	}

