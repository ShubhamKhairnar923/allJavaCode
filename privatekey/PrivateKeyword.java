package privatekey;

class A{
	
	private int a = 10;
	private int b = 10;
	
	private void m1() {
		
		System.out.println("m1 method");
	}
	
	public void display() {
		
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		m1();
	}
	
}



public class PrivateKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A arobj = new A();
		arobj.display();

	}

}
