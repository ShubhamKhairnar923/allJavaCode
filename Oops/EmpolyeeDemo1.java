package Oops;

class Employee
{
	int id , age ;
	String name;
}

public class EmpolyeeDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee e1 = new Employee();
		e1.id = 10;
		e1.age = 23;
		e1.name = "Shubham Khairnar";
		
		Employee e2 = new Employee();
		e2.id = 20;
		e2.age = 35;
		e2.name = "Rohit Shrama";
		
		Employee e[] = new Employee[2];
		
		e[0]=e1;
		e[1]=e2;
		
		System.out.println("Employee details are as follow : ");
		
		for(int i = 0;i<e.length;i++)
		{
			System.out.println(e[i].id+" "+e[i].name+" "+e[i].age);
		}
		
		

	}

}
