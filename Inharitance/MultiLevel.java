package Inharitance;

import java.util.Scanner;

class College
{
	int estyear;
	String cname , location;
	Scanner s = new Scanner(System.in);
	
	public void get()
	{
		System.out.println("Enter collge name , estyear and location : ");
		cname = s.next();
		estyear = s.nextInt();
		location = s.next();	
	}
	public void display()
	{
		System.out.println("collge name is "+cname);
		System.out.println("college established year : "+estyear);
		System.out.println("collge location is "+location);
		
	}
}

class Student extends College{
	
	int rno , std , age;
	String name;
	
	public void get()
	{
		super.get();
		
		System.out.println("Enter student name , rno , std and age ");
		name = s.next();
		rno = s.nextInt();
		std = s.nextInt();
		age = s.nextInt();
	}
	
	public void display() {
		super.display();
		
		System.out.println("Student name is "+name);
		System.out.println("Student roll no is "+rno);
		System.out.println("Student std is "+std);
		System.out.println("Student age is "+age);
	}
}

class Marksheet extends Student{
	
   int total = 0 , phy ,chem , eng , maths , cs1 , cs2;
   double per;
   
   public void get()
   {
	   super.get();
	   
	   System.out.println("Enter marks obtained in ply , chem , eng , maths , cs1 and cs2 :");
	   phy = s.nextInt();
	   chem = s.nextInt();
	   eng = s.nextInt();
	   maths = s.nextInt();
	   cs1 = s.nextInt();
	   cs2 = s.nextInt();
   }
   
   public void display() {
	   
	   super.display();
	   System.out.println("physics marks is "+phy);
	   System.out.println("chem marks is "+chem);
	   System.out.println("engilsh marks is "+eng);
	   System.out.println("maths marks is "+maths);
	   System.out.println("cs1 marks is "+cs1);
	   System.out.println("cs2 marks is "+cs2);
	   
	   
	   total = phy+chem+maths+eng+cs1+cs2;
	   per = total/6.0;
	   
	   System.out.println("Total marks is : "+total);
	    System.out.println("Percentage is : "+per);
   }
   
}

public class MultiLevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Marksheet obj = new Marksheet();
		
		obj.get();
		obj.display();

	}

}
