package oops2;

class SuperClass{
	
	public static void staticmethod() {
		
		System.out.println("super class static method");
	}
}

class SubClass extends SuperClass {
    public static void staticmethod() {
		
		System.out.println("sub class static method");
	}
	
}

public class StaticVAriable2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SuperClass.staticmethod();
		SubClass.staticmethod();
		
		SuperClass obj = new SubClass();
		obj.staticmethod();

	}

}
