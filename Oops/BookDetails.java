package Oops;
import java.util.Scanner;

class Book{
	int pages , addition;
	String bname , aname;
	long isbnno;
	double price;
	

    Scanner s= new Scanner(System.in);
    
    public void getinputs() {
    	
    	System.out.println("Enter Book pages : ");
    	pages = s.nextInt();
    	System.out.println("Enter Book bname : ");
    	bname = s.next();
    	System.out.println("Enter Book addition : ");
    	addition = s.nextInt();
    	System.out.println("Enter Book aname : ");
    	aname = s.next();
    	System.out.println("Enter Book isbnno : ");
    	isbnno = s.nextLong();
    	System.out.println("Enter Book price : ");
    	price = s.nextDouble();
    }
    
    public void display() {
    	System.out.println("Display Book pages : "+pages);
    	System.out.println("Display Book bname : "+bname);
    	System.out.println("Display Book addition : "+addition);
    	System.out.println("Display Book aname : "+aname);
    	System.out.println("Display Book isbnno : "+isbnno);
    	System.out.println("Display Book price : "+price);
		
	}
    
    
    
}

public class BookDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book e = new Book();
		
		e.getinputs();
		e.display();
		

	}

}
