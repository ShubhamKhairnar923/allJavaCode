package Inharitance;

import java.util.Scanner;

class Company
{
	int estyear;
	String cname , location;
	Scanner s = new Scanner(System.in);
	
	public void get() {
		System.out.println("Enter company name , extablished year and location : ");
	    estyear = s.nextInt();
	    cname = s.next();
	    location = s.next();
	}
	
	public void display()
	{
		System.out.println("company estabisheed year : "+estyear);
		System.out.println("company name : "+cname);
		System.out.println("company location at : "+location);
	}
}
	class Employees extends Company{
		
		int id , age ;
		String name , deg ;
		long salary;
		
		public void get()
		{
			super.get();
			
			System.out.println("Enter Employees id , name , designation and salary :  ");
			id = s.nextInt();
			name = s.next();
			age = s.nextInt();
			deg = s.next();
			salary = s.nextLong();
		}
		
		public void display() {
			
			super.display();
			
			System.out.println("Employees id is : "+id);
			System.out.println("Employees name is : "+name);
			System.out.println("Employees age is : "+age);
			System.out.println("Employees designation is : "+deg);
			System.out.println("Employees salary is : "+salary);
		}
	}

	


public class SingleLevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employees obj = new Employees();
		obj.get();
		obj.display();
		

	}

}
