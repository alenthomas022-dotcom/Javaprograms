package array;

import java.util.Scanner;

public class Stringarraypgm {

	public static void main(String[] args)
	{
		String arr[]=new String[3];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your names: ");
		for(int i=0;i<3;i++) 
		{
			arr[i]=sc.next();
		}
		System.out.println("The array is: ");
		//for(int i=0;i<3;i++) 
		//{
		// System.out.print(arr[i]+" ");
		for (String v:arr) 
		{
			System.out.print(v+" ");
		}
	}

}
