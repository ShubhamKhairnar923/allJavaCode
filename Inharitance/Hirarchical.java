package Inharitance;

import java.util.Scanner;

class Soceity{
	
	String sname , location ; 
	int estyear;
	Scanner s = new Scanner(System.in);
	
	public void get()
	{
		System.out.println("Enter Soceity name , estyear and location : ");
		sname = s.next();
		estyear = s.nextInt();
		location = s.next();
	}
	
	public void display()
	{
		System.out.println("Soceity name is :"+sname);
		System.out.println("Soceity estyear is :"+estyear);
		System.out.println("Soceity location is :"+location);
	}
	
}


class Bhk1 extends Soceity{
	
   String wingname;
   long price;
   int noflats;
   
   public void get()
   {
	   super.get();
	   
	   System.out.println("enter bh1 wingname , price and no of flats ");
	   wingname = s.next();
	   price = s.nextLong();
	   noflats = s.nextInt();
   }
   
   public void display()
   {
	   super.display();
	   
	   System.out.println("wingname is :"+wingname);
	   System.out.println("price is :"+price);
	   System.out.println("nofaltes is "+noflats);
   }
}


class Bhk2 extends Soceity{
	
	   String wingname;
	   long price;
	   int noflats;
	   
	   public void get()
	   {
		   
		   System.out.println("enter bh2 wingname , price and no of flats ");
		   wingname = s.next();
		   price = s.nextLong();
		   noflats = s.nextInt();
	   }
	   
	   public void display()
	   {
		  
		   System.out.println("wingname is :"+wingname);
		   System.out.println("price is :"+price);
		   System.out.println("nofaltes is "+noflats);
	   }
	}


class Bhk3 extends Soceity{
	
	   String wingname;
	   long price;
	   int noflats;
	   
	   public void get()
	   {
		   
		   
		   System.out.println("enter bh3 wingname , price and no of flats ");
		   wingname = s.next();
		   price = s.nextLong();
		   noflats = s.nextInt();
	   }
	   
	   public void display()
	   {
		   
		   
		   System.out.println("wingname is :"+wingname);
		   System.out.println("price is :"+price);
		   System.out.println("nofaltes is "+noflats);
	   }
	}

public class Hirarchical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bhk1 obj1 = new Bhk1();
		Bhk2 obj2 = new Bhk2();
		Bhk3 obj3 = new Bhk3();
		
		obj1.get();
		obj1.display();
		obj2.get();
		obj2.display();
		obj3.get();
		obj3.display();
		
		if(obj1 instanceof Bhk1) {
			System.err.println("True");
		}
		else {
			System.out.println("False");
		}
		
		

	}

}
