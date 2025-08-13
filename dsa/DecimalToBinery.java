package dsa;

public class DecimalToBinery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(decimalToBinery(18));

	}
	
	public static String decimalToBinery(int n) {
		
		if(n == 0) {
			return "0";
		}
		String res = "";
		while(n > 0) {
			int rem = n % 2;
			n = n / 2;
			res += rem;
		}
		return new StringBuilder(res).reverse().toString();
		
	}

}
