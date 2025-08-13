package innerclass;

class A //outer class
{
	int x;
	public void info() {
		
		B obj = new B();
		obj.y=10;
		System.out.println("first method info of outer class A");
		System.out.println("value of y of inner class B is "+obj.y);
		obj.show();
	}
	
	public void display() {
		System.out.println("Second method info of inner class B");
		x=5;
		System.out.println("value of outer class memeber x is "+x);
	}
	
	class B{ //inner class
		int y;
		public void show() {
			System.out.println("inner class B show method");
			display();
		}
	}
}

class C{ //external class
	public void help() {
		System.out.println("external class c help method");
	}
}

public class InnerClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A obj = new A();
		obj.info();
		C obj1 = new C();
		obj1.help();
		

	}

}
