package packagedemo;

public  class Arithmatic {
	
	
	 static int add=0,sub,mul=1;
	static double div,mod;
	public static  void addition(int num1 , int num2) {
		
		add = num1 + num2;
		System.out.println("addition of "+add);
	}
	
     public static void subtraction(int num1 , int num2) {
		
		sub = num1 - num2;
		System.out.println("subtraction of "+sub);
	}
     
     public static void multiplication(int num1 , int num2) {
 		
 		mul = num1 * num2;
 		System.out.println("multiplation of "+mul);
 	}
     
     public static void division(double num1 , double num2) {
 		
 		div = num1 / num2;
 		System.out.println("divsion of "+div);
 	}
     
     public static void module(double num1 , double num2) {
 		
 		mod = num1 % num2;
 		System.out.println("module of "+mod);
 	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

	}

}
