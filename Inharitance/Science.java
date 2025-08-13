package Inharitance;

class Faculty{
	
	long salary=45000;
}

public class Science extends Faculty {
	
	long bonus=2000;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Science obj = new Science();
		
		System.err.println("faculty salary is : "+obj.salary);
		System.out.println("bouns amount is : "+obj.bonus);

	}

}
