package conditional_statements;

public class Nestedifpgm 
{

	public static void main(String[] args) 
	{
		int age=19,weight=56;
		if(age>=18) 
		{
			if(weight>=50) //only execute if the 1st condition is true
			{
				System.out.println("Eligible for blood donation...!");
			}
			else // execute when 2nd conditiion is false
			{
				System.out.println("Not eligible for blood donation because you're under weight.");
			}
		}
		else //execute when 1st condition is false
		{
			System.out.println("Not eligible.");
		}

	}

}
