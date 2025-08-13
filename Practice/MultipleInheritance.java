package Practice;

import java.util.Scanner;

class College{
	
	String name , location ;
	int estyear;
	Scanner s = new Scanner(System.in);
	
	public void get()
	{
		System.out.println("Enter the details of the College name , estyear and location ");
		name = s.next();
		estyear = s.nextInt();
		location = s.next();
	}
	public void display() {
		
		System.out.println("College name is : "+name);
		System.out.println("College estyear is : "+estyear);
		System.out.println("College location is : "+location);
	}
}

interface Sports{
	
	public static final String choice = "yes";	
	public void participation();
}

class Student extends College implements Sports{
	
	String name;
	int rno , std ;
	long fees;
	
	public void get() {
		super.get();
		System.out.println("Enter the details of student name , rno ,std and fees");
		name = s.next();
		rno = s.nextInt();
		std = s.nextInt();
		fees = s.nextLong();
	}
	public void display() {
		super.display();
		System.out.println("Student name is "+name);
		System.out.println("Student roll number is "+rno);
		System.out.println("Student standerd is "+std);
		System.out.println("Student fees is "+fees);
	}
	
	public void participation() {
		System.out.println("Student are participate in sports");
	}
}

public class MultipleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student obj = new Student();
		obj.get();
		obj.display();
		
		Sports ref;
		ref = new Student();
		ref.participation();

	}

}
