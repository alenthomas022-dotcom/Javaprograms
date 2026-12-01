package Abstraction_pkg;
interface BasicAnimal
{
	abstract public void eat();
	abstract public void sleep();
}
class Monkey{
	public void jump() {
		System.out.println("Monkey is jumping");
	}
	public void bite() {
		System.out.println("Monkey is bitting");
	}
}
class Humans extends Monkey implements BasicAnimal{
	public void speak(){
		System.out.println("Human is Speaking");
	}
	@Override
	public void eat() {
		System.out.println("Human is eating");	
	}

	@Override
	public void sleep() {
		System.out.println("Human is sleeping");	
	}
}
public class Human {

	public static void main(String[] args) 
	{
		Humans obj=new Humans();
		obj.eat();
		obj.sleep();
		obj.speak();
		obj.jump();
		obj.bite();
		


	}

}
