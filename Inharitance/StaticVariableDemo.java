package Inharitance;

class Employee1
{
	static long salary;
	static
	{
		salary=40000;
	}
	public void display()
	{
		System.out.println(salary);
	}
}

public class StaticVariableDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee1 e1 = new Employee1();
//		e1.display();//40000
		e1.salary = 45000;
		e1.display(); //45000
//		System.out.println(Employee1.salary);
		Employee1 e2 = new Employee1();
//		e2.salary = 20000;
//		System.out.println(Employee1.salary);
		
		

	}

}
