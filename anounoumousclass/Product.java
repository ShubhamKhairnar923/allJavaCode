package anounoumousclass;

import java.util.Scanner;


public class Product implements Cloneable
{
	int pid;
	String pname;
	double pcost;
	//product class constructor
	public Product(int pid,String pname,double pcost)
	{
		this.pid = pid;
		this.pname = pname;
		this.pcost = pcost;
	}
	//method that print the details on the console
	public void showdetails()
	{
		System.out.println("product id: "+pid);
		System.out.println("product name: "+pname);
		System.out.println("product cost: "+pcost);
	}
	

	public static void main(String[] args)throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		
		//reading values of the product from the user
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter product id");
		int pid = sc.nextInt();
		System.out.println("Enter product name");
		String pname = sc.next();
		System.out.println("Enter product cost");
		double pcost = sc.nextDouble();
		System.out.println("---------product Details---------");
		
		Product p1 = new Product(pid,pname,pcost);
		
		//cloning the object of the product class using the clone() method
		
		Product p2 = (Product) p1.clone();
		//invoking the method to print detail
		
		p2.showdetails();

	}

}
