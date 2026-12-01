package array;

import java.util.Scanner;

public class single_array {

	public static void main(String[] args)
	{
		 int[] arr = new int[5];
		 Scanner sc=new Scanner(System.in);
	        System.out.println("Enter 5 numbers:");

	        for (int i = 0; i < 3; i++) {
	            arr[i] = sc.nextInt();
	        }
	        System.out.println("Array elements:");
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	}
}
