package iterative_statements;

public class While_true {

	public static void main(String[] args) 
	{
		int i=1;
		while(true) //executing while loop without condition
		{
			System.out.println(i);
			i++;
			if (i==5) 
			{
				break ; // to terminate the execution or stop the while loop
			}
		}
	}

}
