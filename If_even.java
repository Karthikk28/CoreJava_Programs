import java.util.Scanner;

public class If_even {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		//Input
		
		System.out.println("enter n value");
		int n=sc.nextInt();
		
		//process
		
		if(n%2==0)
			
		//Output
			
		{
			System.out.println("Even number");
		}
        
		else
		{
			System.out.println("odd number");
		}
	}

}
