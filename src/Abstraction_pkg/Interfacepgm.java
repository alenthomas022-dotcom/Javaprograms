package Abstraction_pkg;
interface Bike {

    abstract public void speedlimit();

    public void accelerate();
}
class Honda implements Bike {

    @Override
    public void speedlimit() {
        System.out.println("Honda Speed limit");
    }

    @Override
    public void accelerate() {
        System.out.println("Honda acceleration");
    }
}
class Himalaya implements Bike {

    @Override
    public void speedlimit() {
        System.out.println("Himalaya Speed limit");
    }

    @Override
    public void accelerate() {
        System.out.println("Himalaya acceleration");
    }
}

public class Interfacepgm {

	public static void main(String[] args) 
	{
	    // Normal way of calling methods

        Honda ob = new Honda();

        ob.speedlimit();
        ob.accelerate();

        Himalaya ob1 = new Himalaya();

        ob1.speedlimit();
        ob1.accelerate();
        
        // Creating object using interface reference

        Bike obj = new Honda(); // interface ref name=new classname

        obj.speedlimit();
        obj.accelerate();

        obj = new Himalaya();

        obj.speedlimit();
        obj.accelerate();
        //obj.normalmthd(); // we cannot call class method using an interface reference 
        }
	}

