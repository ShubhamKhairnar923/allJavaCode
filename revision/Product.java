package revision;

import java.util.Scanner;

public class Product implements Cloneable {

	int pid;
	String pname;
	double pcost;
	
	public Product(int pid,String pname , double pcost)
	{
		this.pid = pid;
		this.pname = pname;
		this.pcost = pcost;
	}
	
	public void showDetails()
	{
		System.out.println("product id "+pid);
		System.out.println("product name "+pname);
		System.out.println("product cost "+pcost);
		
	}
	
	public static void main(String[] args) throws CloneNotSupportedException{
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter product id");
		int pid = sc.nextInt();
		System.out.println("Enter product name");
		String pname = sc.next();
		System.out.println("Enter product cost");
		double pcost = sc.nextDouble();
		System.out.println("----------product details-----------");
		
		Product p1 = new Product(pid,pname,pcost);
		
		Product p2 = (Product) p1.clone();
		
		p2.showDetails();

	}

}
