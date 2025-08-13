package Practice;

public class Type5Example1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , j , s ,sp , r;
		
		sp=0;
		r=7;
		
		for(i=1;i<=4;i++)
		{
			for(s=1;s<=sp;s++)
			{
				System.out.print(" ");
			}
			for(j=1;j<=r;j++)
			{
				System.out.print("*");
			}
			sp++;
			r=r-2;
		    System.out.println();
		}

	}

}
