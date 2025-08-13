package patterns;

public class Type3Example4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int i , j , sp , s , k ;
		
		sp=4;
		k=1;
		
		for(i=1;i<=5;i++)
		{
			for(s=1;s<=sp;s++)
			{
				System.out.print(" ");
			}
			
			for(j=1;j<=i;j++)
			{
				System.out.print(""+k);
				
			}
			sp--;
			k++;
			System.out.println();
		}

	}

}
