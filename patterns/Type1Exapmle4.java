package patterns;

public class Type1Exapmle4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int i , j ,k=65;
			
			for(i=1;i<=26;i++)//for rows 5 5 
			{
				for(j=1;j<=i;j++) //for coloum
				{
					System.out.print(" "+(char)k);
				}
				k++;
				System.out.println();
			}


	}

}
