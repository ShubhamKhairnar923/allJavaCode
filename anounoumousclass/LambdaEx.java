package anounoumousclass;

interface A2{
	
	void m1(int a);
}

public class LambdaEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Lambda expression for function interface
		
		A2 a1 = (b)->{
			System.out.println("b= "+b);
			System.out.println("welcome");
		};
		
		System.out.println("Hello");
		
		a1.m1(100);
		
	}

}
