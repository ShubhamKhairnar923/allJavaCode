package anounoumousclass;

interface A{
	
	void m1();
}

public class AnounimousClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Annonymous inner class
		A a1 = new A()
		{
			public void m1()
			{
				System.out.println("m1 method called");
			}
		};
		a1.m1();

	}

}
