package nastedclass1;

public class StaticNastedClass1 {
	
	static int s = 200;
	
	static class InnerTest{
		
		void display()
		{
			System.out.println("The value is : "+s);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StaticNastedClass1.InnerTest in = new StaticNastedClass1.InnerTest();
		in.display();

	}

}
