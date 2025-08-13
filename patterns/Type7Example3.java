package patterns;

public class Type7Example3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int r , i , j , s , sp , k;
			
			sp=4;
			k=65;
			
			for(r=1;r<=5;r++) //rows
			{
				for(s=1;s<=sp;s++) //space
				{
					System.out.print(" ");
				}
				
				for(i=65;i<=k;i++) //RHS
				{
					System.out.print((char)i);
				}
				
				for(j=k-1;j>=65;j--) //LHS
				{
					System.out.print((char)j);
				}
				k++;sp--;
				System.out.println();
			}
			
			
			
			
				
				sp=1;
				k=68;
				
				for(r=1;r<=4;r++) //rows
				{
					for(s=1;s<=sp;s++) //space
					{
						System.out.print(" ");
					}
					
					for(i=65;i<=k;i++) //RHS
					{
						System.out.print((char)i);
					}
					
					for(j=k-1;j>=65;j--) //LHS
					{
						System.out.print((char)j);
					}
					k--;sp++;
					System.out.println();
				}


	}

}
