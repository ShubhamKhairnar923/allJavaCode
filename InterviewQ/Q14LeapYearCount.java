package InterviewQ;

public class Q14LeapYearCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        int i , c=0;
		
		for(i=1990;i<=2050;i++)
		{
			if((i%4 == 0 && i%100 != 0) || (i %400 == 0)) {
				c++;
			}
		}
		System.out.println("Leap year count is : "+c);

	}

}
