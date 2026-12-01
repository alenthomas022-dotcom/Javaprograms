package stringpackage;

import java.util.Scanner;

public class String_reverse {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String s = sc.nextLine();
        String words[] = s.split(" ");
        for(String v:words)
        {
        	System.out.println(v);
        }
        
        int index=words.length - 1; // find last index position
        String rev=" ";
        for (int i =index ; i >= 0; i--) 
         {
        	rev=rev+words[i]+" ";
        }
        System.out.print("Reversed value is: "); 
        System.out.println(rev);
	}
}

