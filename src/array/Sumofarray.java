package array;

import java.util.Scanner;

public class Sumofarray
{

	public static void main(String[] args) 
	{
		int arr[]=new int[3];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your numbers: ");
		int sum=0;
		for(int i=0;i<3;i++) 
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("The array is: ");
		for(int v:arr)
		{
			System.out.print(v+" ");
		}
		
		for (int i=0;i<3;i++)
		{
			sum=sum+arr[i];
			System.out.println();
		}
		System.out.println("The sum is: "+ sum);
	}
}
	