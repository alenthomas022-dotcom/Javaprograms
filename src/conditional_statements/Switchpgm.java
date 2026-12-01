package conditional_statements;

public class Switchpgm 
{

	public static void main(String[] args)
	{
		int n=5;
		
		switch(n)
		{
		   case 1:System.out.println("Sunday");
		   break;//to exit from the condition after execution
		   
		   case 2:System.out.println("Monday");
		   break;
		   
		   case 3:System.out.println("Tuesday");
		   break;
		   
		   case 4:System.out.println("Wednesday");
		   break;
		   
		   case 5:System.out.println("Thursday");
		   break;
		   
		   case 6:System.out.println("Friday");
		   break;
		   
		   case 7:System.out.println("Saturday");
		   break;
		   
		   default:System.out.println("Invalid input");
		}
	}

}
