package dsa;

public class DifferenceOfSums {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public int DifferenceOfSums(int n , int m) {
		
		int x = n / m;
		
		int num2 = x*(x+1)/2;
		
		int num1 = n * (n+1)/2 - num2;
		
		return num1 - num2;
	}

}
