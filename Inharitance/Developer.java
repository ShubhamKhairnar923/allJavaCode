package Inharitance;

class Employeess
{
	int salary=50000;
}
class Salary {
	
	int bonus=3000;
	int total;
	public void display() {
		
		Employeess e = new Employeess();
		total = e.salary+bonus;
		System.out.println("employee salary is : "+total);
	}
}

public class Developer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Salary s = new Salary();
		s.display();

	}

}
