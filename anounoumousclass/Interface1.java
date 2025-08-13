package anounoumousclass;

interface A1{
	
	void m1();
}

interface B1{
	
	void m2();
}

interface C1 extends A1,B1{
	
	void m3();
}

class D1 implements C1{
	
	public void m1() {
		System.out.println("m1 method");
	}
	public void m2() {
		System.out.println("m2 method");
	}
	public void m3() {
		System.out.println("m3 method");
	}
}

public class Interface1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		C1 c = new D1();
		
		c.m1();
		c.m2();
		c.m3();
		

	}

}
