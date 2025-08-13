package Quetions;

public class Divisible2or3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i;
		
		for(i=1;i<=150;i++)
		{
			if(i%2==0) {
				System.out.println(i +" is divisble by Two");
			}
			else if(i%3==0) {
				System.out.println(i +" is divisble by Three");
			}
			else {
				System.out.println(i+" not divisble by 2 or 3");
			}
		}

	}

}
