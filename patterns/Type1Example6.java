package patterns;

public class Type1Example6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int i , j , k ;
			
			for(i=1;i<=5;i++)//for rows 5 5 
			{
				k=65;
				for(j=1;j<=i;j++) //for coloum
				{
					System.out.print(" "+(char)k);
					k++;
				}
				System.out.println();
			}

	}

}
