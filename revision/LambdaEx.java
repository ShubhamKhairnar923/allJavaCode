package revision;

interface A5
{
	void m1(int m1);
}

public class LambdaEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A5 a = (b)->{
			System.out.println("b= "+b);
			System.out.println("Welcome");
		};
		System.out.println("hello");
         
		a.m1(1000);
	}

}
