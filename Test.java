
public class Test {
	
	static int a = 10;
	int b = 20;
	
	public static void display() {
		static int ab = 100;
		final int abc = 100;
		System.out.println(a);
		System.out.println(b);
		System.out.println(ab);
	}
	
	public void abc() {
		static int aaa=10;
		System.out.println(a);
		System.out.println(b);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Test.display();
		Test a = new Test();
		a.abc();

	}

}
