package iterative_statements;

public class Breakcontinue {
	public static void main(String[] args)
	{
		for(int i=1;i<=10;i++) 
		{
			if (i==5)
			{
				//break; //to terminate iteration
				continue; // skip particular value and print remaining values
			}
			System.out.println(i);
		}
	}
}
