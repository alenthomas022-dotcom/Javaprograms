package Abstraction_pkg;

interface bikedetails
{
	abstract public void colour();
	abstract public void speed();
}

interface vehicle
{
	abstract  public void model();
}

class Yamaha implements bikedetails,vehicle //multiple inheritance
{

	@Override
	public void model() {
		System.out.println("Model Method");
		
	}

	@Override
	public void colour() {
		System.out.println("Colour Method");
		
	}

	@Override
	public void speed() {
		System.out.println("Speed Method");
		
	}
	
}

public class Interface_multiple {

	public static void main(String[] args) {
		Yamaha obj=new Yamaha();
		obj.model();
		obj.colour();
		obj.speed();

	}

}

