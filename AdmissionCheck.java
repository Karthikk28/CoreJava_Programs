import java.util.Scanner;
public class AdmissionCheck {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Do you have ID card? (yes/no): ");
        String id = sc.next();
        if (id.equalsIgnoreCase("yes")) {
            System.out.print("Is exam fee paid? (yes/no): ");
            String fee = sc.next();
            if (fee.equalsIgnoreCase("yes")) {
                System.out.print("Is seat number assigned? (yes/no): ");
                String seat = sc.next();
                if (seat.equalsIgnoreCase("yes")) {
                    System.out.println("Allowed to write exam");
                } else {
                    System.out.println("Seat not assigned");
                }
            } else {
                System.out.println("Fee pending");
            }
        } else {
            System.out.println("ID card missing");
        }
       
    }
}
