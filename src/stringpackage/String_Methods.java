package stringpackage;

public class String_Methods
{
	public static void main(String[] args) 
	{
		String s1="hello";
		String s2="Hello";
		String s3=new String("Hello");
//		if(s2==s3) //the o/p will be false bcoz == always compare reference number not the values.
//		{
//			System.out.println("Values are equal");
//		}
//		else {
//			System.out.println("Values are not equal");
//		}
		
		//equals()
		if(s2.equals(s3))
		{
			System.out.println("Values are equal");
		}
		else 
		{
			System.out.println("Values are not equal");
		}
		
		//equals ignore case()
		if(s1.equalsIgnoreCase(s2)) //check only values are same 
		{
			System.out.println("Values are equal");
		}
		else 
		{
			System.out.println("Values are not equal");
		}
		
		//CONCAT()
		String s4="World";
		System.out.println(s1.concat(" "+s4)); //HEllo World
		
		//CONTAINS()
		System.out.println(s4.contains("Wo"));//True
		
		//toUpperCase()
		System.out.println(s1.toUpperCase()); //HELLO
		
		//toLowerCase()
		System.out.println(s1.toLowerCase()); //hello
		
		//length()
		System.out.println(s1.length());//5
		
		//Trim() - to remove whitespaces from starting/ending
		String s5="   Hai";
		System.out.println("Before trim: "+s5);
		System.out.println("After trim: "+ s5.trim());
		
		//Starts with / Ends with- start/ends  with specific word or letter
		String s6="Hello Everyone Good Morning";
		System.out.println(s6.startsWith("Hello"));
		System.out.println(s6.endsWith("Morning"));	
		
		//Char at (index position)- starts with o
		System.out.println(s6.charAt(8));
		
		//Sub string(start index,end index)
		System.out.println(s6.substring(0,15));// we can get the values upto 15 not 15
		
		//Split()-split sentences based on condition
		String result[]= s6.split(" ");
		for(String v:result)
		{
		System.out.println(v);
		}
		System.out.println("The number of words: "+result.length);//count
		
		
		//toCharArray()-to retrieve a single  character from string
		String s7= "Alen Thomas"; 	
		char arr[]=s7.toCharArray();
		System.out.println("Result to char array:");
		for(char c:arr) 
		{
			System.out.println(c);	
		}
		
		//Replace
		System.out.println(s6.replace("Hello","Hai"));
		
	}
}
