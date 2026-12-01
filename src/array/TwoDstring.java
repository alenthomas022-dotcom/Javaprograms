package array;

import java.util.Scanner;

public class TwoDstring {

	public static void main(String[] args) 
	{
		String arr[][]=new String[2][3];	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the values: ");
		for (int i=0;i<2;i++) 
		{
			for(int j=0;j<3;j++)
			{
				arr[i][j]=sc.next();
			}
		}
		System.out.println("The values are: ");
		for(int i=0;i<2;i++)
		{
			System.out.println();
			for(int j=0;j<3;j++) 
			{
				System.out.print(arr[i][j]+" ");
			}
			
		}

	}

}
