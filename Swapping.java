import java.util.Scanner;

public class Swapping {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		//input
		
		System.out.println("enter a value");
		int a=sc.nextInt();
		System.out.println("enter b value");
		int b=sc.nextInt();
		
		//process
		
		int temp=a;
		    a=b;
		    b=temp;
		    
		//Output
		 System.out.println("after swapping");  
		 System.out.println(a);
		 System.out.println(b);

	}

}
