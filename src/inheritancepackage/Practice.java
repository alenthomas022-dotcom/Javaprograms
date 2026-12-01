package inheritancepackage;

//1. Parent Class (`Member`)
//Declare instance variables: `name`, `age`, and `salary`. Implement a method `printDetails()` that prints the values of these variables.
//
//Child Classes
//Employee: Inherit from `Member` and add an additional variable named `specification`
//
//Manager: Inherit from `Member` and add an additional variable named `department`
//
//Display all details about the employee and manager.
class Members {
    String name = "Alen";
    int age = 23;
    int salary = 25000;
    public void printDetails() 
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }
}
class Employee extends Members 
{
    String specification = "Software Testing";
}
class Manager extends Members 
{
    String department = "Testing";
}
public class Practice 
{
	public static void main(String[] args)
	{
		  Employee x = new Employee();
	        x.printDetails();
	        System.out.println("Specification: " + x.specification);
	        Manager y = new Manager();
	        y.printDetails();
	        System.out.println("Department: " + y.department);
	}

}
