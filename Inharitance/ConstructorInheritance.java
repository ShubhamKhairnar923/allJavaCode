package Inharitance;

class Base1{
	
	Base1(){
		System.err.println("default constructor of base class ");
	}
	
	public void show() {
		System.out.println("base class show method");
	}
}

class Deriveds extends Base1{
	
	Deriveds(){
		System.out.println("default constructor of derived class");
	}
	public void show() {
		
		System.out.println("derived class show method");
	}
	
}

class Child extends Deriveds{
	
	Child(){
		System.out.println("default constructor of child class");
	}
}

class Subchild extends Child{
	
	Subchild(){
		System.out.println("default constructor of subchild class");
	}
}

public class ConstructorInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Child obj = new Child();
		Subchild obj = new Subchild();
//		obj.show();

	}

}
