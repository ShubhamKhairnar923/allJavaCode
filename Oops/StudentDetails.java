package Oops;

import java.util.Scanner;

class Student{
	
	int rno , age , std;
	String name;
	long fees;
	
    Scanner s= new Scanner(System.in);
	
	public void getinputs() {
		System.out.println("Enter student rno : ");
		rno = s.nextInt();
		System.out.println("Enter student name : ");
		name = s.next();
		System.out.println("Enter student age : ");
		age = s.nextInt();
		System.out.println("Enter student std : ");
		std = s.nextInt();
		System.out.println("Enter student fees : ");
		fees = s.nextLong();
	}
	
	public void display() {
		System.out.println("Display student rno : "+rno);
		System.out.println("Display student name : "+name);
		System.out.println("Display student age : "+age);
		System.out.println("Display student std : "+std);
		System.out.println("Display student fees : "+fees);
		
	}
}

public class StudentDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student e = new Student();
		
		e.getinputs();
		e.display();

	}

}
