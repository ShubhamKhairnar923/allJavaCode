package interfaces1;

interface A1{
	void m1();
	int speed=60;
}

class B1 implements A1{
	
	public void m1(){
		System.out.println("m1 method");
	}
}

public class FunctionalInterface2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A1 a = new B1();
		a.m1();
//		a.speed=70;
		System.out.println(a.speed);

	}

}
