package Oops;

import java.util.Scanner;

class Building{
	
	String buildingname , location , buildername;
	int flats , wings , floors;
	long price1bhk , price2bhk;
	
	Scanner s = new Scanner(System.in);
	
	public void getinputs() {
		System.out.println("Enter building buildingname : ");
		buildingname = s.next();
		System.out.println("Enter building flats : ");
		flats = s.nextInt();
		System.out.println("Enter building location : ");
		location = s.next();
		System.out.println("Enter building wings : ");
		wings = s.nextInt();
		System.out.println("Enter building buildername : ");
		buildername = s.next();
		System.out.println("Enter building floors : ");
		floors = s.nextInt();
		System.out.println("Enter building price1bhk : ");
		price1bhk = s.nextLong();
		System.out.println("Enter building price2bhk : ");
		price2bhk = s.nextLong();
		
	}
	
	public void display() {
		System.out.println("Display building buildingname : "+buildingname);
		System.out.println("Display building flats : "+flats);
		System.out.println("Display building location : "+location);
		System.out.println("Display building wings : "+wings);
		System.out.println("Display building buildername : "+buildername);
		System.out.println("Display building floors : "+floors);
		System.out.println("Display building price1bhk : "+price1bhk);
		System.out.println("Display building price2bhk : "+price2bhk);
	}
}

public class BuildingDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Building e = new Building();
		
		e.getinputs();
		e.display();
		

	}

}
