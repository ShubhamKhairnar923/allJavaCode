package oops2;

class X{
	
	public final void m1() {
		
	}
	
	public void m2() {
		
		System.out.println("parent class m2 method");
	}
}

class Z extends X{
	
	public void m1() {
		
	}
	
	public void m() {
		System.out.println("child class m2 method");
	}
}

public class FinalKeywordMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
