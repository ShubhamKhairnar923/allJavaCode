package Interfaces;

interface A{
	public void info();
}

interface B{
	public void display();
}

interface C extends A,B{
//	default void info() {
//		System.out.println("info method of interface A");
//	}
//	
//	default void display() {
//		System.out.println("display method of interface B");
//	}
	
	public void show();
}

class D implements C{
	
	public void info() {
		System.out.println("interface A info method implementation");
	}
	
	public void display() {
		System.out.println("interface B display method implementation");
	}
	
	public void show() {
		System.out.println("interface c show method implementation");
	}
}

public class ExtendedInterfaceDemo  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		c ref = new ExtendedInterfaceDemo();
//		
//		ref.info();
//		ref.display();
		
		C ref;
		ref=new D();
		ref.info();
		ref.display();
		ref.show();

	}

}
