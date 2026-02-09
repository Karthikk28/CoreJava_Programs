import java.util.Scanner;
public class AdmissionDecision {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter entrance score: ");
	        int entrance = sc.nextInt();
	        System.out.print("Enter interview score: ");
	        int interview = sc.nextInt();
	        System.out.print("Enter age: ");
	        int age = sc.nextInt();
	        if (entrance >= 60) {
	            if (interview >= 50) {
	                if (age >= 18) {
	                    System.out.println("Admission Granted");
	                } else {
	                    System.out.println("Underage");
	                }
	            } else {
	                System.out.println("Interview Failed");
	            }
	        } else {
	            System.out.println("Entrance Failed");
	        }
	   
	    }
	}

