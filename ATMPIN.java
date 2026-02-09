import java.util.Scanner;
public class ATMPIN {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please insert your card inserted? (yes/no): ");
        String inserted = sc.next();
        if (inserted.equalsIgnoreCase("yes")) {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();
            if (pin == 1234) {
                System.out.println("Access Granted");
            } else {
                System.out.println("Wrong PIN");
            }
        } else {
            System.out.println("Please insert your card");
        }
    
	}
}

