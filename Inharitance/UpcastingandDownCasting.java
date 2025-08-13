package Inharitance;

class Base {
	
	public void display() {
		System.out.println("Base class display() method  ");
		
//		Derived dobj = new Derived()
	}
}

class Derived extends Base {
	public void show() {
		
//		super.display()
		
		System.out.println("Base class show() method  ");
	}
}

public class UpcastingandDownCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Base b = new Derived(); //Upcasting
		b.display();
		
		Derived d = (Derived)b; //Downcasting
		
		d.show();

	}

}
