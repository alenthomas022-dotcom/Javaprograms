package polymorphismpkg;

public class Mthd_Overloading {

	public void add(int a,int b) {
		System.out.println("Method 1: "+ (a+b));
	}
	
	public void add(int a,int b,int c) {
		System.out.println("Method 2: "+ (a+b+c));
	}
	
	public void add(int a,double b) {
		System.out.println("Method 3: "+ (a+b));
	}
	
	public void add(double a,int b) {
		System.out.println("Method 4: " + (a+b));
	}
	
	
	
	public static void main(String[] args) 
	{
		Mthd_Overloading obj=new Mthd_Overloading();
		obj.add(6, 8);//method 1
		obj.add(2, 5, 7);//method 2
		obj.add(8, 5.2);//method 3
		obj.add(1.2, 5);//method 4
		
	}

}
