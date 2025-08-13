package anounoumousclass;

interface A{
	
	void m1();
}

interface B extends A{
	
	void m2();
}

class C implements B{
	
	public void m1() {
		System.out.println("m1 method");
	}
	public void m2() {
		System.out.println("m2 method");
	}
}

public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B b = new C();
		b.m1();
		b.m2();
	}
}
