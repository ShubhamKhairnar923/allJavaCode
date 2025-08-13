package InterviewQ;

public class Q8Reverse2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 124 , t;
		
		while(n!=0) {
			t = n % 10;
			System.out.print(t);
			n = n/10;
		}
		

	}

}
