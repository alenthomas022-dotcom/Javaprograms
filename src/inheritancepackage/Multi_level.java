package inheritancepackage;

class Animal//parent class
{
	int a=10;
	public void animalmethod() 
	{
		System.out.println("animal class method");
	}
}
class Dog extends Animal// child class of animal
{ 
	public void dogmethod() {
		System.out.println("dog class method");
	}
}
class Puppy extends Dog // Child class of dog
{
	public void puppymethod() {
		System.out.println("Puppy Class Method");
	}
}


public class Multi_level {

	public static void main(String[] args) 
	{
		Puppy obj=new Puppy();
		System.out.println("Value of a = "+obj.a); //calling parent class(Animal) variable using child class object
		obj.animalmethod();//calling parent class(Animal) method using child class object
		obj.dogmethod();//calling parent class(Dog) method using child class object
		obj.puppymethod();//calling Child class(Puppy) method using child class object
	}

}
