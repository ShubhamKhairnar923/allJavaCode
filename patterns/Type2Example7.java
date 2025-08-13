package patterns;

public class Type2Example7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , j , k;
		  k=65;
		for(i=1;i<=5;i++) {
		
			for(j=5;j>=i;j--)
			{
				System.out.print(" "+(char)k);
				
			}
			k++;
			System.out.println();
		}

	}

}
