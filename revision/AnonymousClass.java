package revision;

interface A3
{
	void m1();
}

public class AnonymousClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A3 a = new A3()
				{
			        public void m1()
			        {
			        	System.out.println("m1 method");
			        }
				};
            a.m1();
	}

}
