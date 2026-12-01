package Abstraction_pkg;
interface Tvremote{
	abstract public void poweron();
	abstract public void poweroff();	
}
interface SmartTv extends Tvremote // inherit one interface from other using extends keyword
{
	abstract public void display();
}
class Samsung implements SmartTv //the samrt tv is inherited from Tv remote
{
	@Override
	public void display() {
		System.out.println("Display method");	
	}
	@Override
	public void poweron() {
		System.out.println("Power ON method");	
	}
	@Override
	public void poweroff() {
		System.out.println("Power OFF method");	
	}	
}

public class Interface_pgm2 {
	public static void main(String[] args) 
	{
		Samsung obj=new Samsung();
		obj.display();
		obj.poweron();
		obj.poweroff();
	}

}
