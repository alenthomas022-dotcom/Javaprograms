package Encapsulation_and_exception;

class Employee{
	private int id=5;
	private String name="Alen";
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
}
public class Encapsulationpgm {

	public static void main(String[] args) {
		Employee obj=new Employee();
		//System.out.println("Value of Id: "+obj.id); // ID is a private variable we cannot access from outside the class
		System.out.println("Value of id: "+obj.getId()); //accessing pvt variable with the help of getter.
		obj.setId(10);
		System.out.println("Value of id after updation: "+obj.getId()); // value of id after updation
		System.out.println("The name :  "+obj.getName());
		obj.setName("Alen thomas");
		System.out.println("The name after updation:  "+obj.getName());

		
	}

}
