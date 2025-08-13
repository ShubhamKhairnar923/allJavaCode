package Inharitance;

interface First{
	
	public void info();
	
	interface Second{
		public void show();
	}
}

class IntDemo implements First.Second{
	
	public void info() {
		System.out.println("outer interface info method");
	}
	
	public void show() {
		System.out.println("inner interface info method");
	}
	
	public void display() {
		System.out.println("class method");
	}
	
	
}

public class NastedInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		IntDemo obj = new IntDemo();
		obj.info();
		obj.show();
		obj.display();

	}

}
