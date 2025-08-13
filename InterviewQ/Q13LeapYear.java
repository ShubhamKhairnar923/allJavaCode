package InterviewQ;

public class Q13LeapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i;
		
		for(i=1990;i<=2050;i++)
		{
			if((i%4 == 0 && i%100 != 0) || (i %400 == 0)) {
				System.out.println("Leap year is : "+i);
			}
		}

	}

}
