package InterviewQ;

import java.util.Scanner;

public class Q22ArrayTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int m , n , i , j , sum=0;
		double avg;
		
		int a[][] = new int[10][10];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter order of matrix A ");
		m = sc.nextInt();
		n = sc.nextInt();
		
		System.out.println("Enter matrix element ");
		
		for(i=0;i<m;i++) {
			for(j=0;j<n;j++) {
				a[i][j] = sc.nextInt();
			}
		}
		
		System.out.println("Element in matrix formate are as follows : ");
		
		for(i=0;i<m;i++) {
			for(j=0;j<n;j++) {
				System.out.println(a[i][j]+" ");
			}
		}
		
		for(i=0;i<m;i++) {
			for(j=0;j<n;j++) {
				sum = sum + a[i][j];
			}
		}
		System.out.println("Sum of elements : "+sum);
		avg = sum/(m*n);
		System.out.println("Average of elements :"+avg);

	}

}
