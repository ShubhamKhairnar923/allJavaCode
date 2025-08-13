package Practice;

public class Type2Example9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , j , k;
		
		for(i=1;i<=5;i++)
		{
			k=65;
			for(j=5;j>=i;j--)
			{
				System.out.print(" "+(char)k);
				k++;
			}
			System.out.println();
		}

	}

}
