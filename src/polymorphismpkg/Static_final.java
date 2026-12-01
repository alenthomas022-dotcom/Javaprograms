package polymorphismpkg;

public class Static_final {
	
	int a=5;
	static String company="Luminar";
	final double pi= 3.14;
	static final double pi_value = 4.14;
	
	public static void main(String[] args)
	{
		Static_final obj=new Static_final();
		System.out.println("Value of A: "+obj.a);
		
		System.out.println("Company: "+company);//it is a ststic variable so we can call this without the help of object
		company="Luminar Technolab";
		System.out.println("Company: "+company);
		System.out.println("Value of pi: "+obj.pi);
		System.out.println("Value of pivalue: "+pi_value);
		//obj.pi=4.15  - we can't update the value if it is final variable	
	}

}
