package array;
import java.util.Scanner;
public class Largest_valueofarray {
	public static void main(String[] args) 
	{
		int arr[]=new int[3];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your numbers: ");
		int large=0;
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
			if(arr[i]>large);
			large=arr[i];
			System.out.println();
		}
		System.out.println("The largest number  is: "+ large);
	}
}
