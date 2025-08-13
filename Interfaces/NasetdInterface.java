package Interfaces;

interface Firsts{ //outer class
	
	public void info();
	
	interface Second{  //inner class
		public void show();
	}
}

class IntDemo implements Firsts.Second{
	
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

public class NasetdInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		IntDemo obj = new IntDemo();
		obj.info();
		obj.show();
		obj.display();
		
//		Firsts.Second ref;
//		ref = new IntDemo();
//		ref.info();
//    	ref.show();
//		ref.display();

	}

}
