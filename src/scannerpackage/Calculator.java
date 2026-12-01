package scannerpackage;

import java.util.Scanner;
public class Calculator {
	public static void main(String[] args)
	{
		int a;
		int b;
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers: ");
		a= sc.nextInt();
		b=sc.nextInt();
        System.out.println("Enter your operation +,-,*,/  ");
        char c=sc.next().charAt(0);
        switch(c)
		{
			case '+':System.out.println(a+b);
			break;
			
			case '-':System.out.println(a-b);
			break;
			
			case '*':System.out.println(a*b);
			break;
			
			case '/':System.out.println(a/b);
			break;
			
			default:System.out.println("Invalid input");
		}
	
	}

}
