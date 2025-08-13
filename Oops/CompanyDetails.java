package Oops;

import java.util.Scanner;

class Company{
	
	String cname , location , numemp;
	int eyear , nobranches;
	
Scanner s= new Scanner(System.in);
	
	public void getinputs() {
		System.out.println("Enter company name : ");
		cname = s.next();
		System.out.println("Enter company EstablishYear : ");
		eyear = s.nextInt();
		System.out.println("Enter company Location : ");
		location = s.next();
		System.out.println("Enter company number of braches : ");
		nobranches = s.nextInt();
		System.out.println("Enter company number of Empolyess : ");
		numemp= s.next();
	}
	
	public void display() {
		System.out.println("Display company name : "+cname);
		System.out.println("Display company EstablishYear : "+eyear);
		System.out.println("Display company location : "+location);
		System.out.println("Display company number of branches : "+nobranches);
		System.out.println("Display company number of employess : "+numemp);

	}
	
}

public class CompanyDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Company c = new Company();
		
		c.getinputs();
		c.display();
		

	}

}
