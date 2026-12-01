package practice;
import java.util.Scanner;
public class Countchar
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter your full name: ");
        String a= sc.nextLine();

        int count = 0;
        for(int i = 0; i < a.length(); i++)
        {
            if(a.charAt(i) != ' ') 
            {
                count++;
            }
        }
        System.out.println("Number of characters = " + count);
	}

}
