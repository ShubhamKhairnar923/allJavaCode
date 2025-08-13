package Polymorphism;

class A{
	
	public void display() {
		System.out.println("Base class display method");
	}
}

class B extends A{
	
	public void display() {
		System.out.println("Derived class display method");
	}
}

class C extends A{

	public void display() {
		System.out.println("Child class display method");
	}
}

public class DMDDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A ref;
		ref=new A();
		ref.display();
		ref=new B();
		ref.display();
		ref=new C();
		ref.display();

	}

}
