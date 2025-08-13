package revision;

class Calculator
{
	public int add(int num1 , int num2)
	{
		return num1+num2;
	}
	
	public double add(double num1 , double num2)
	{
		return num1+num2;
	}
	
	public int add(int num1 , int num2 , int num3) {
		return num1+num2+num3;
	}
}

public class PolymorphisamOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Calculator c = new Calculator();
		int sum1 = c.add(10,10);
		System.out.println(sum1);
		
		double sum2 = c.add(10.2,10.8);
		System.out.println(sum2);
		
		int sum3 = c.add(10,10,10);
		System.out.println(sum3);

	}

}
