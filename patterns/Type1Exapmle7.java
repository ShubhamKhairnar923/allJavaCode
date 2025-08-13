package patterns;

public class Type1Exapmle7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int i , j , k ;
			   k=1;
			for(i=1;i<=5;i++)//for rows 5 5 
			{
			
				for(j=1;j<=i;j++) //for coloum
				{
					System.out.print(" "+k);
					k++;
				}
				System.out.println();
			}

	}

}
