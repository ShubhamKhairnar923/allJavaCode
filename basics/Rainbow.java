package basics;

import java.util.*;

public class Rainbow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String color;
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the rainbow color");
		color = s.next();
	    System.out.println("your color is "+color);
	    if(color.equalsIgnoreCase("voilet")) {
	    	System.out.println("You select the color is voilet");
	    }
	    else if(color.equalsIgnoreCase("red")) {
	    	System.out.println("You select the color is red");
	    }
	    else if(color.equalsIgnoreCase("orange")) {
	    	System.out.println("You select the color is orange");
	    }
	    else if(color.equalsIgnoreCase("yellow")) {
	    	System.out.println("You select the color is yellow");
	    }
	    else if(color.equalsIgnoreCase("green")) {
	    	System.out.println("You select the color is green");
	    }
	    else if(color.equalsIgnoreCase("blue")) {
	    	System.out.println("You select the color is blue");
	    }
	    else if(color.equalsIgnoreCase("indigo")) {
	    	System.out.println("You select the color is indigo");
	    }
	    else {
	    	System.out.println("Please enter the rainbow color");
	    }

	}

}
