package access_modifierpkg1;

public class Sample {

	public static void main(String[] args) 
	{
		Access_modifierprgm obj=new Access_modifierprgm ();    //the varaible are contained in the class
		//System.out.println("Private variable: "+obj.a);      //we can't access pvt variable from outside the class
		System.out.println("Default variable: "+obj.b);
		System.out.println("Protected variable: "+obj.c);
		System.out.println("Public variable: "+obj.d);

	}

}
