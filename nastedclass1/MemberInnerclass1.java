package nastedclass1;

//member inner class:-non static class created inside a class but outside a method

public class MemberInnerclass1 {
	
	private int a = 100;
	
	class InnerTest{
		
		void display()
		{
			System.out.println("The value of a = "+a);
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MemberInnerclass1 t = new MemberInnerclass1();
		MemberInnerclass1.InnerTest intest = t.new InnerTest();
		intest.display();

	}

}
