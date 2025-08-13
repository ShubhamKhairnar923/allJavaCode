package Oops;

import java.util.Scanner;

class Employees
{
	int id , age , exp;
	String name , dept , desg;
	long salary;
	
	Scanner s= new Scanner(System.in);
	
	public void getinputs() {
		System.out.println("Enter employess Id : ");
		id = s.nextInt();
		System.out.println("Enter employess name : ");
		name =  s.next();
		System.out.println("Enter employess age : ");
		age = s.nextInt();
		System.out.println("Enter employess dept : ");
		dept = s.next();
		System.out.println("Enter employess exp : ");
		exp = s.nextInt();
		System.out.println("Enter employess desg : ");
		desg = s.next();
		System.out.println("Enter employess salary : ");
		salary = s.nextLong();
	}
	
	public void display() {
		System.out.println("Display employe id : "+id);
		System.out.println("Display employe name : "+name);
		System.out.println("Display employe age : "+age);
		System.out.println("Display employe department : "+dept);
		System.out.println("Display employe experiace : "+exp);
		System.out.println("Display employe designation : "+desg);
		System.out.println("Display employe salary : "+salary);
	}
}

public class EmployesDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employees e = new Employees();
		
		e.getinputs();
		e.display();

	}

}
