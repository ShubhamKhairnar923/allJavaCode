package Practice;

public class Type4Example8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , j , s , sp , k ;
		sp=0;
		k=65;
		
		for(i=1;i<=5;i++)
		{
            for(s=1;s<=sp;s++)
            {
            	System.out.print(" ");
            }
            for(j=5;j>=i;j--)
            {
            	System.out.print(""+(char)k);
            	k++;
            }
            sp++;
            System.out.println();
		}

	}

}
