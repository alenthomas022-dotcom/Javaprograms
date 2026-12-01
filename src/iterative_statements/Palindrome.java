package iterative_statements;

import java.util.Scanner;

public class Palindrome
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int a=sc.nextInt();
		int rem,rev	=0;
		int temp=a;
		
		while(a>0) 
		{
			rem=a%10;
			rev=(rev*10)+rem; //0*10+3=3   3*10+2=32   32*10=1=321

			a=a/10;// 123/10=12  12/10=1   1/10=0	
		}
		System.out.println("The reversed values is: "+rev);
		
		if(temp==rev) 
		{
			System.out.println("This is palindrome.");
		}
		else
		{
			System.out.println("Not palindrome");
		}
	}

}
