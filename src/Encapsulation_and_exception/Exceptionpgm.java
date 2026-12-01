package Encapsulation_and_exception;

public class Exceptionpgm {

	public static void main(String[] args) {
		
		try // contains code which may occur exception
		{
			
		int a=10;
		int b=0;
		double c=a/b;
		System.out.println("Result: "+c);
		}
		catch(Exception e) 
		{
			System.out.println(e.getMessage());
		}
		System.out.println("Hallo"); // execute only after execute previous line

	}

}
