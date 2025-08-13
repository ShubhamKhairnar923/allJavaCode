package patterns;

public class Type2Example6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , j , k;
	
		for(i=1;i<=5;i++) {
			k=1;
			for(j=5;j>=i;j--)
			{
				System.out.print(" "+k);
				k++;
			}
			
			System.out.println();
		}
		
	

	}

}
