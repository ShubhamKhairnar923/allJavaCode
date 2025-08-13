package interfaces1;

interface AA{
	
	void m1();
	
	default void m2() {
		
		System.out.println("This is a default method");
		m4();
	}
	
	static void m3() {
		
		System.out.println("This is static method");
	}
	
	private void m4() {
		
		System.out.println("This is private method");
	}
	
}

class BB implements AA{
	
	public void m1() {
		
		System.out.println("this a abstract method");
	}
}

public class Interface3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AA a = new BB();
		a.m1();
		a.m2();
		AA.m3();
		
		

	}

}
