package access_modifierpkg1;

public class Access_modifierprgm {

	private int a=10;//pvt variable
	int b=15;//default variable
	protected int c=20;// protected variaable
	public int d=25;//public variable
	

	public static void main(String[] args) 
	{
		Access_modifierprgm obj=new Access_modifierprgm ();
		System.out.println("Private variable: "+obj.a);
		System.out.println("Default variable: "+obj.b);
		System.out.println("Protected variable: "+obj.c);
		System.out.println("Public variable: "+obj.d);
	}

}
