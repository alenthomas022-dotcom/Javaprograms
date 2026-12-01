package scannerpackage;

public class Variabletypes 
{

	int a; // instance variable
	int b; // instance variable
	static int c=10; // static variable
	public void display() 
	{
		System.out.println("Value of a: "+a);
		System.out.println("Value of b: "+b);
		System.out.println("Value of c: "+c);
		
		int x=15; // local variable
		System.out.println("Value of x: "+x);
	}

	
	public static void main(String[] args)
	{
		Variabletypes obj = new Variabletypes(); // object decleration
		obj.a=2; //assigning values to instance variable
		obj.display();
		System.out.println("Value of instance variable: "+obj.b); //calling instance variable with the help of object
		System.out.println("Value of static variable: "+c); // calling static variable without object
		
		//System.out.println(obj.x); // we cannot call it outside display method

	}

}	
