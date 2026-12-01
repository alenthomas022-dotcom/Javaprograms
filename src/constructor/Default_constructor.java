package constructor;

public class Default_constructor {
	
	int age;
	String name;
	
	public static void main(String[] args) 
	{	
		Default_constructor obj=new Default_constructor(); //Default_constructor-it is a default constructor without parameter
		obj.display();
	}
	public void display() {
		System.out.println("Age: "+age); // age=0  -default
		System.out.println("Name: "+name); // name = null  -default
	}

}
