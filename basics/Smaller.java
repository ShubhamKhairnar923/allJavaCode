package basics;
import java.util.Scanner;

public class Smaller {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n1,n2,n3;
		Scanner s = new Scanner(System.in);
		System.out.println("enter any 3  numbers");
		n1 = s.nextInt();
		n2 = s.nextInt();
		n3 = s.nextInt();
		System.out.println("first number is "+n1);
		System.out.println("first second is "+n2);
		System.out.println("first third is "+n3);
		if(n1<n2 && n1<n3) {
			System.out.println("Smaller number is "+n1);
		}
		if(n2<n1 && n2<n3) {
			System.out.println("Smaller number is "+n2);
		}
		if(n3<n1 && n3<n2) {
			System.out.println("Smaller number is "+n3);
		}
		
		

	}

}
