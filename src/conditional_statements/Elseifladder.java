package conditional_statements;

public class Elseifladder
{

	public static void main(String[] args) 
	{
		int a=5,b=9,c=15;
		if(a>b && a>c) // it will execute only if first condition is true
		{
			System.out.println("A is greater");
		}
		
		else if(b>a && b>c) // it will execute if 1st condition is false
		{
			System.out.println("B is greater");
		}
		else // it will execute if both condition is false
		{
			System.out.println("C is greater");
		}

	}

}
