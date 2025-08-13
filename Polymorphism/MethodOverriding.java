package Polymorphism;

class Base{
	
	public void display() {
		
		System.out.println("Base class display method ");
	}
}

class Derived extends Base{
	
public void display() {
	super.display();
		System.out.println("Base class overiden display method ");
	}
	
}

public class MethodOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Derived obj = new Derived();
		
		obj.display();

	}

}
