package javapackage;

public class Operatorspgm {

	public static void main(String[] args) 
	{
		
		//Arithmatic Operators
		System.out.println("Arithmatic Operators");
		System.out.println(" ");
		int a=5;
		int b=3;
		System.out.println("Addition: "+(a+b));
		System.out.println("Subtraction: "+(a-b));
		System.out.println("Multiplication: "+(a*b));
		System.out.println("Division: "+(a/b));//quotient value=1
		System.out.println("Modulus: "+(a%b)); //Remainder value=2
		//
		System.out.println(" ");
		
		
		//Assignment operators
		System.out.println("Assignment Operators");
		System.out.println(" ");
		//a=b(the value of b is stored to a)
		System.out.println("A +="+ (a+=b));//a = a+b(the updated value of a is 8)
		System.out.println("A -="+ (a-=b));//a = a-b (updated value of a is 5)
		System.out.println(" ");
		
		
		//Relational operators (The result will be displayed as boolean values)true or false
		System.out.println("Realational Operators");
		System.out.println(" ");
		System.out.println("Value of a: "+a);
		System.out.println("Value of b: "+b);
		System.out.println("Equal: "+ (a==b)); //false
		System.out.println("Not equal: "+ (a!=b));//true
		System.out.println("Greater than value: "+ (a>b));//true
		System.out.println("Less than value: "+ (a<b));//false
		System.out.println("Greater than or equal value: "+ (a>=b));//true
		System.out.println("Less than or equal value: "+ (a<=b));//false
		System.out.println(" ");
		
		
		//Logical operators
		System.out.println("Logical Operators");
		System.out.println(" ");
		String username="abc";
		String password="123";
		System.out.println("AND: "+(username=="abc" && password=="123"));//if both condition is true the result will be true otherwise false
		System.out.println("OR: "+(username=="abc" || password=="1234"));//if any one condition is true the result will be true
		System.out.println("NOT: "+(!(username=="abc")));
		System.out.println(" ");
		
		
		//Unary operaor
		System.out.println(" ");
		System.out.println("Unary opertors.");
		System.out.println(" ");
		int i=3;
		System.out.println("Post Increment: ");
		System.out.println(i); // current value
		System.out.println(i++); // here the value of i increased but they print value the initial value
		System.out.println(i); // the changed value
		System.out.println(" Pre increment:");
		int j=10;
		System.out.println(++j); //here the incremented updated value should print first
		System.out.println(--j); // value should be decreased 
		System.out.println(" ");
		
		
		//Ternary operators
		System.out.println("Ternary operators ");
		System.out.println(" ");
		int x=30 , y=40;
		String s=x>y ? "x is greater":"y is greater";//if condition true the first condition will print,if false secondd condition will print
		System.out.println(s);
		
		Boolean s1=x>y ? true:false;
		System.out.println(s1);
	}

}
