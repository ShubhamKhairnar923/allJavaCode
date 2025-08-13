package Interfaces;

import java.util.Scanner;

class College
{
	String name , location;
	int estyear;
	
	Scanner s = new Scanner(System.in);
	public void get() 
	{
		System.out.println("Enter the college name , estyeear and location");
	    name = s.next();
		estyear = s.nextInt();
		location = s.next();
		
	}
	
	public void display() {
		
		System.out.println("college name is "+name);
		System.out.println("college location  is "+location);
		System.out.println("college estyear is "+estyear);
	}
}

 interface Sports{
	 
	 public static final String choice="yes";
	 public void participation();
		 
	 
 }
 
 class Student extends College implements Sports
 {
	 String sname;
	 int rno , std;
	 long fees;
	 
	 public void get()
	 {
		 super.get();
		 System.out.println("Enter student name , roll no , fees and standard ");
		 sname = s.next();
		 rno = s.nextInt();
		 fees =s.nextLong();
		 std = s.nextInt();
	 }
	 public void display() {
		 super.display();
		 System.out.println("student name is : "+name);
		 System.out.println("student nrollno is : "+rno);
		 System.out.println("student fees is : "+fees);
		 System.out.println("student standard is : "+std);
	 }
	 
	 public void participation() {
		 System.out.println("student has participed in sports");
	 }
 }

public class MultipleInhertaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student obj = new Student();
		obj.get();
		obj.display();
		
		Sports s;
		s= new Student();
		s.participation();
		
		
		

	}

}
