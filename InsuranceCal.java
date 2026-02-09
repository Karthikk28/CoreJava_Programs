import java.util.Scanner;
public class InsuranceCal {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter age: ");
	        int age = sc.nextInt();
	        if (age < 18) {
	            System.out.println("Not eligible");
	        } else {
	            System.out.print("Enter vehicle type (car/bike): ");
	            String vehicle = sc.next();
	            double premium = 0;
	            if (vehicle.equalsIgnoreCase("car")) {
	                premium = 5000;
	            } else if (vehicle.equalsIgnoreCase("bike")) {
	                premium = 2000;
	            } else {
	                System.out.println("Invalid vehicle type");
	                sc.close();
	                return;
	            }
	            if (age > 50) {
	                premium = premium * 0.90;
	            }
	            System.out.printf("Premium =", premium);
	        }
	        
	    }
	}

