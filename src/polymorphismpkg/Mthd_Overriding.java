package polymorphismpkg;
class Parent
{
	public void qualification()
	{
		System.out.println("BCA");
	}
}
class Child extends Parent
{
	//1.right click    2.source     3.override/implement methods
	
	@Override
	public void qualification() 
	{
		System.out.println("B.Tech");
		super.qualification();//calling immediate parent class method.
	}
}

public class Mthd_Overriding {

	public static void main(String[] args) 
	{
		Child n=new Child();
		n.qualification();	
		
//		Parent p=new Parent();
//		p.qualification();
			
	}
}
