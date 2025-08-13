package interfaces1;

@FunctionalInterface
interface A{
	void m1();
}

class B implements A{
	
	public void m1(){
		System.out.println("m1 method");
	}
}

public class FunctionalInterface1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A a = new B();
		a.m1();

	}

}
