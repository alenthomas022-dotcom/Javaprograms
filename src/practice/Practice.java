package practice;

public class Practice {

	public static void main(String[] args) 
	{
		 // 1) Input: int a = 20, b = 30 
		//Swap without a variable. Output: b = 20, a = 30
        int a = 20;
        int b = 30;
        
        //int c=a;
        //a=b;
        //b=c;
        
         //20 + 30 =(a=50)    
        a = a + b;
        
         //50 - 30 = (b=20)
        b = a - b;
        
         //50 - 20 = (a=30)
        a = a - b;

        System.out.println("1. a = " + a);
        System.out.println("   b = " + b);


//        //2) Write a program to check if the two numbers 23 and 45 are equal.
		int x = 23;
        int y = 45;

       System.out.println("2. Equal: " + (x == y));
		
        //3) Assign values of variables a and b as 55 and 70 respectively,
        //and then check if both the conditions a < 50 and a < b are true.
        int p = 55;
        int q = 70;
        
        System.out.println("3. a < 50: " + (p < 50));
        System.out.println("   a < b: " + (p < q));
        System.out.println("   Both conditions: " + (p < 50 && p < q));

//
//        //4) Input: int a = 17 Print the second digit. output 7
		
        int s = 17;

        System.out.println("4. Second digit: " + (s % 10));
	}

}
