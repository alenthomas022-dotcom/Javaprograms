package scannerpackage;

import java.util.Scanner;

public class Scannerinput {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your name: ");
		String n=sc.next();
		
		System.out.println("Enter your Roll number: ");
		int r=sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter your Address: ");
		String a=sc.nextLine();
		
		System.out.println("Enter your Grade: ");
		char g=sc.next().charAt(0);
		
		System.out.println("Enter your Height: ");
		double h=sc.nextDouble();
		
		System.out.println("Name: "+n);
		System.out.println("Roll number: "+r);
		System.out.println("Address: "+a);
		System.out.println("Grade: "+g);
		System.out.println("Height: "+h);
	}

}
