package oops2;

public class StaticMethod { //square method is not a instance method
	
	public static int square (int num) {
		
		return num*num;
	}

	public static void main(String[] args) { //static method can not access instance method or insatnce variable directly
		// TODO Auto-generated method stub
		
		int number=5;
		int result=square(number);
		System.out.println("square of "+number+" is: "+result);

	}

}
