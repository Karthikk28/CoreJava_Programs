import java.util.Scanner;

public class If_digits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n  values");
		int n=sc.nextInt();
		if(n>=0 && n<=9)
		{
			System.out.println("singel digit");
		}
		else if(n>=10 && n<=99)
		{
			System.out.println("double digit");
		}
		else if(n>=100 && n<=999)
		{
			System.out.println("triple digit");
		}
		else
		{
			System.out.println("more than triple digit");
		}
	}

}
