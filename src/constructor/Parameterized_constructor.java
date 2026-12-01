package constructor;

public class Parameterized_constructor {

	int age;
	String name;
	//access modifier classname(parameters){} -Syntax for parameterized constructor
	public Parameterized_constructor(int age,String name) 
	{
		this.age=age;// "this" refers to instance variable
		this.name=name; 
	}
	
	public void display() // normal method
	{ 
		System.out.println("Age: "+age);
		System.out.println("Name: "+name);
	}
	
	public static void main(String[] args)
	{
		Parameterized_constructor obj =new Parameterized_constructor(10,"Alen"); //the call is pass to Parameterized_constructor and the value is assign to instance variable
		obj.display();
	}

}
