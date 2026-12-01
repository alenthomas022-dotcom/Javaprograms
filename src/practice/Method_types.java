package practice;
public class Method_types {
	public static void main(String[] args) 
	{	
		Method_types obj=new Method_types();
		int result=obj.add(2,5);//calling method addition to store the result to variable
		System.out.println("Addition: "+result);
		obj.sub();// calling method subtraction
		obj.multi(2,6); // calling method multi and passing parameters
		obj.div();
		int value=obj.div();//calling method div to stor the value
		System.out.println("Divison: "+ value);
		//System.out.println("Divison: "+obj.div());	
	}
	//1. method with parameter and with return type
	public int add(int a,int b) { //the parameter will get the value when it's called
		return a+b;	//the value will be return here
	}
	//2. method without parameter and without return
	int x=15, y=10;
	public void sub(){
		System.out.println("Subtraction: "+(x-y));
	}
	//3. Method with parameter and without return
	public void multi(int a,int b){
		System.out.println("Multiplication: "+(a*b));
	}
	//4.Method without parameter and with return type
	public int div()
	{
		return x/y;
	}
	
}
