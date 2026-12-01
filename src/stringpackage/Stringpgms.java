











package stringpackage;

import java.util.Scanner;

public class Stringpgms {

	public static void main(String[] args) 
	{
//		3. i/p  String s="Good morning everyone"
//		 Check whether the word "morning" is present or not
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value: ");
		String s1=sc.nextLine();
		System.out.println(s1.contains("morning"));

	}

}
