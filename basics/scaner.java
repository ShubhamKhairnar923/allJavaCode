package basics;

import java.util.Scanner;

public class scaner {
   
  public static void main(String[] args) {
	
	  String fn,ln;
	  
	  Scanner s = new Scanner(System.in);
	  System.out.println("Enter YOur First Name");
	  System.out.println("Enter YOur Second Name");
	  
	  fn = s.next();
	  ln = s.next();
	  
	  System.err.println("First name is "+fn);
	  System.err.println("Second name is "+ln);
}
}
