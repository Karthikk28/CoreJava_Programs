import java.util.Scanner;
public class UserLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String User = "admin";
        String Pass = "password";
        int attempts = 0;
        boolean success = false;
        while (attempts < 3) {
            System.out.print("Username: ");
            String user = sc.next();
            System.out.print("Password: ");
            String pass = sc.next();
            if (user.equals(User) && pass.equals(Pass)) {
                System.out.println("Login successful");
            } else {
                System.out.println("Invalid credentials");
            }
            attempts++;
        }
        if (!success) {
            System.out.println("Access denied Too many attempts.");
        }
      
    }
}
