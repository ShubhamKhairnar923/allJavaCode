package oops2;

class A{
	
	int x=10;
	static int y=20;
	
	public void m1() {
		
		System.out.println("m1 method");
		System.out.println("inside m1 x = "+x);
		System.out.println("inside m1 y = "+y);
		m2();
	}
	
	public static void m2() {
		
//		System.out.println("x "+x); error
//		m1(); error
		
//		System.out.println("y "+y);
		System.out.println("m2 method");
	}
}

public class StaticMethod1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A a = new A();
		a.m1();
//		A.m2();

	}

}
