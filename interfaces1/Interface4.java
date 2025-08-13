package interfaces1;

interface AA{
	
	void m1();
	
	default void m2();
	
	static void m3();
	
	private void m4();
	
}

class BB implements AA{
	
	public void m1() {
		
		System.out.println("this a abstract method");
	}
}

public class Interface4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
