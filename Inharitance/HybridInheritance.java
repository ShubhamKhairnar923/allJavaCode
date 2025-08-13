package Inharitance;

import java.util.Scanner;
class Colleges{
	
	String cname , location;
	int estyear;
	
	Scanner s = new Scanner(System.in);
	public void get() {
		System.out.println("Enter college name , estyear and location ");
		cname=s.next();
		estyear=s.nextInt();
		location = s.next();
	}
	
	public void display() {
		System.out.println("college name is : "+cname);
		System.out.println("college estyear is : "+estyear);
		System.out.println("college location is : "+location);
	}
}

class Students extends Colleges{
	
	String sname ;
	int std , rno , eng , maths , phy , chem , cs1 ,cs2;
	
	public void get() {
		super.get();
		
		System.out.println("Enter students sname , std and roll no ");
		sname=s.next();
		std=s.nextInt();
		rno = s.nextInt();
		System.out.println("Enter marks ");
		eng = s.nextInt();
		maths = s.nextInt();
		phy = s.nextInt();
		chem = s.nextInt();
		cs1 = s.nextInt();
		cs2 = s.nextInt();	
	}
	
	public void display() {
		
		super.display();
		
		System.out.println("student name is : "+sname);
		System.out.println("student std is : "+std);
		System.out.println("student rno is : "+rno);
		System.out.println("student eng marks is : "+eng);
		System.out.println("student maths marks is : "+maths);
		System.out.println("student phy marks is : "+phy);
		System.out.println("student chem marks is : "+chem);
		System.out.println("student cs1 marks is : "+cs1);
		System.out.println("student cs2 marks is : "+cs2);
	}
}

interface Sport{
	
	public static final String choice="yes";
	
	public void participates();
}

class Result extends Students implements Sport{
	
	int total = 0;
	double per;
	
	public void participates() {
		
		if(choice.equalsIgnoreCase("yes"))
		{
			System.out.println("student has participate in sports");
		}
		else {
			System.out.println("student has not participate in sports");
		}
	}
	
	public void display() {
		super.get();
		super.display();
		if(choice.equalsIgnoreCase("yes")) {
			System.out.println("student has participate in sports");
			total = eng + maths + phy + chem + cs1 +cs2+50;
			per = total/7.0;
			System.out.println("total marks is obtained by "+total);
			System.out.println("total per is obtained by "+per);
		}
		else {
			System.out.println("student has not participate in sports");
			total = eng + maths + phy + chem + cs1 +cs2;
			per = total/6.0;
			System.out.println("total marks is obtained by "+total);
			System.out.println("total per is obtained by "+per);
		}
	}
	
}

public class HybridInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Result obj = new Result();
		obj.display();
		
//		Sport s;
//		s=new Result();
//		s.participates();

	}

}
