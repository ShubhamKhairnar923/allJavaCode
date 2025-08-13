package Practice;

public class Type1Example5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , j , k;
		k=65;
		for(i=0;i<=5;i++)
		{
			for(j=0;j<=i;j++)
			{
				System.out.print(" "+(char)k);
				k++;
			}
			System.out.println();
		}

	}

}
