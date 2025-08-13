package Encapsulation;

interface A
{
	void m1();
	void m2();
}

class B implements A //impementation is hidden
{
   public void m1() {
	   System.out.println("class B m1 method");
   }
   public void m2() {
	   System.out.println("class B m2 method");
   }
}

class C implements A
{
	 public void m1() {
		  System.out.println("class c m1 method");
	   }
	   public void m2() {
		   System.out.println("class c m2 method");
	   }
}

public class Abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A a = new B();
		a.m1();
		a.m2();
		
		A a1 = new C();
		a1.m1();
		a1.m2();
		
		

	}

}
