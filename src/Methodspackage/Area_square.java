package Methodspackage;

public class Area_square {
	int square() {
        int side = 5;
        return side * side;
	}

	public static void main(String[] args) 
	{
		 Area_square  a = new  Area_square ();

        int result = a.square();

        System.out.println("Area of Square = " + result);

	}

}
