package javapackage;

public class Datatypepgm {

	public static void main(String[] args) 
	{
		byte byteNumber = 10; 
		System.out.println("Byte value: "+byteNumber);
	
		short shortNumber = 5;
		System.out.println("Short number value: "+ shortNumber);
		
		int intNumber=57;
		System.out.println("Int Value: "+ intNumber);
		
		long longNumber = 1234567987L;
		System.out.println("Long Number: "+ longNumber);
		
		float floatNumber = 13.7F;
		System.out.println("Float value: "+floatNumber);
		
		double doubleNumber=89.4566;
		System.out.println("Double value: "+doubleNumber);	
		
		boolean booleanValue= 39>28;
		System.out.println("Boolean value:"+ booleanValue);
		
		
		//char value should be enclosed with in single quote (' ')
		char characterValue = 'a';
		System.out.println("Character value: "+ characterValue);
		//char value should accept special characters
		char charSymbol= '$';
		System.out.println("Character symbol: "+ charSymbol);
		
		
		//string value should be enclosed with in double quote(" ")
		//The first letter of string should be capital bcoz it is a predefined Class
		String stringValue= "Alen";
		System.out.println("String value: "+ stringValue);
	}

}