package Inharitance;

class A{
	
	A(){
		System.out.println("default constructor of base class A");
	}
	A(int a){
		System.out.println("value of a is "+a);
	}
}

class B extends A{
	
	B(){
		System.out.println("default constructor of  class B");
	}
	B(int m , int n){
		super(m);
		System.out.println("value of m is "+m);
		System.out.println("value of n is "+n);
	}
}

class C extends B{
	C(){
		System.out.println("default constructor of  class c");
	}
	C(int x , int y , int z){
		super(x,y);
		System.out.println("value of x is "+x);
		System.out.println("value of y is "+y);
		System.out.println("value of z is "+z);
	}
}
public class ParamertizedConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		C obj = new C(1,2,3);
		C c = new C();
		

	}

}
