package patterns;

public class Type7Example1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i , j , r ,s ,sp;
		sp=3;
		r=1;
		
		for(i=1;i<=4;i++) {
			for(s=1;s<=sp;s++) {
				System.out.print(" ");
			}
			
			for(j=1;j<=r;j++)
			{
				System.out.print("*");
			}
			System.out.println();
			sp--;
			r=r+2;
		}
		
		
		
		
		sp=1;
		r=5;
		
		for(i=1;i<=3;i++) {
			for(s=1;s<=sp;s++) {
				System.out.print(" ");
			}
			
			for(j=1;j<=r;j++)
			{
				System.out.print("*");
			}
			System.out.println();
			sp++;
			r=r-2;
		}

	}

}
