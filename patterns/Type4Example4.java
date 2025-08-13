package patterns;

public class Type4Example4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int i , j , sp , s , k;
			
			sp=0;
			k=1;
			
			for(i=1;i<=5;i++)
			{
				for(s=1;s<=sp;s++)
				{
					System.out.print(" ");
				}
				
				for(j=5;j>=i;j--)
				{
					System.out.print(""+k);
				}
				sp++;
				k++;
				System.out.println();
			}

	}

}
