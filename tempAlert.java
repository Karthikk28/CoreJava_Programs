import java.util.Scanner;
public class tempAlert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();
        if (temp > 40) {
            System.out.println("Very Hot");
        } else if (temp >= 30) {
            System.out.println("Hot");
        } else if (temp >= 20) {
            System.out.println("Normal");
        } else if (temp >= 10) {
            System.out.println("Cold");
        } else {
            System.out.println("Freezing");
        }
      
    }
}
