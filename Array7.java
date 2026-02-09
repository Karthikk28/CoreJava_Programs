//WJP to read 2-d array elements and print them in matrix form?

import java.util.Scanner;

public class Array7 {

	public static void main(String[] args) {
	int[][]a=new int[2][2];
	Scanner sc=new Scanner(System.in);
	System.out.println("enter 2d array elements");
    for(int i=0;i<=1;i++)
    {
    	for(int j=0;j<=1;j++)
    	{
    		a[i][j]=sc.nextInt();
    	}
    }
    System.out.println("the array elements are");
    for(int i=0;i<=1;i++)
    {
    	for(int j=0;j<=1;j++)
    	{
    		System.out.print(a[i][j]+"  ");
    	}
    	System.out.println();
    }
	}

}

