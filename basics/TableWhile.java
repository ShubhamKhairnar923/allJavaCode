package basics;
import java.util.Scanner;

public class TableWhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , n;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter any number : ");
		
		n = s.nextInt();
		System.out.println("Mathamaticsl table for "+n+" are as follows");
		
		i = 1;
		while(i<=10)
		{
			System.out.println(n+" x "+i+" = "+(n*i));
			i++;
		}

	}

}
