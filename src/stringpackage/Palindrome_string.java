






package stringpackage;

import java.util.Scanner;

public class Palindrome_string {

	public static void main(String[] args) 
	{
		 Scanner sc = new Scanner(System.in);
		 System.out.print("Enter a word: ");
	     String s = sc.next();
	     String rev = "";

	        for(int i = s.length() - 1; i >= 0; i--) {
	            rev = rev + s.charAt(i);
	        }

	        if(s.equalsIgnoreCase(rev))
	            System.out.println("Given Word is Palindrome");
	        else
	            System.out.println("Given Word is Not Palindrome");

	}

}
