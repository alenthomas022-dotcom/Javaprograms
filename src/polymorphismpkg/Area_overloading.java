package polymorphismpkg;

public class Area_overloading {

	    public void area(int a) {
	        System.out.println("Area of Square : " + (a * a));
	    }

	    public void area(int l, int b) {
	        System.out.println("Area of Rectangle : " + (l * b));
	    }

	    public void area(int b, double h) {
	        System.out.println("Area of Triangle : " + (0.5 * b * h));
	    }
	
	public static void main(String[] args)
	{
		Area_overloading obj1 = new Area_overloading();

        obj1.area(5);
        obj1.area(3, 2);
        obj1.area(3, 4.5);

	}

}

