package access_modifierpkg2;

import access_modifierpkg1.Access_modifierprgm;

public class Access2 extends Access_modifierprgm // access2 is the child class of Access_modifierprgm
{

	public static void main(String[] args) 
	{
		Access2 obj=new Access2();
		//System.out.println("Private variable: "+obj.a);    //  a is a pvt variable  cannot acces
		//System.out.println("Default variable: "+obj.b);    // b is an default variable so canot access it
		System.out.println("Protected variable: "+obj.c);
		System.out.println("Public variable: "+obj.d);

	}

}
