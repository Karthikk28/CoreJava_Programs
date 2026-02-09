import java.util.Scanner;

public class XpowerY {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
	//Input
		
		System.out.println("enter x value");
		int x=sc.nextInt();
		System.out.println("enter y value");
		int y=sc.nextInt();
		
	//Process
		
		double result=Math.pow(x,y);
		
	//Output
		
		System.out.println("XpowerY="+result);
		
		
		

	}

}
