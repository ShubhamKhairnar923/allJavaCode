package patterns;

public class Type1Exapmle8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , j , k ;
		 
		for(i=1;i<=5;i++)//for rows 5 5 
		{
			k=1;
		
			for(j=1;j<=i;j++) //for coloum
			{
				System.out.print(" "+k);
				k++;
			}
			System.out.println();
		}


	}

}
