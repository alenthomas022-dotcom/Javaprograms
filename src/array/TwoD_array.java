package array;

import java.util.Scanner;

public class TwoD_array {

	public static void main(String[] args)
	{
		// 2X3 matrix rows=2 columns =3
		int arr[][]=new int[2][3];	
		Scanner sc=new Scanner(System.in);
//		arr[0][0]=5; // 
//		arr[0][1]=9;
//		arr[0][2]=6;
//		arr[1][0]=5;
		System.out.println("Enter the values: ");
		for (int i=0;i<2;i++) 
		{
			for(int j=0;j<3;j++)
			{
				arr[i][j]=sc.nextInt();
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
