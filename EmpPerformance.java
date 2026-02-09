import java.util.Scanner;
public class EmpPerformance {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter rating (1–5): ");
	        int rating = sc.nextInt();
	        System.out.print("Enter years of service: ");
	        int years = sc.nextInt();
	        if (rating >= 4 && years >= 5) {
	            System.out.println("Promotion + Bonus");
	        } else if (rating >= 4) {
	            System.out.println("Bonus only");
	        } else if (rating == 3) {
	            System.out.println("Satisfactory");
	        } else {
	            System.out.println("Improvement Needed");
	        }
	       
	    }
	}

