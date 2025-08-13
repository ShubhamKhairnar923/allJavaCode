package revision;

class A //parent class
{
	int a = 10;
	
	public void MethodA() {
		System.out.println("class A method");
	}
}

class B extends  A{ //child class
	
	int b = 20;
	
	public void MethodB() {
		System.out.println("class B method");
	}
}



public class SingleInheritanceP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B b1 = new B();
	    System.out.println(b1.b);
	    System.out.println(b1.a);
	    b1.MethodA();
	    b1.MethodB();

	}

}
