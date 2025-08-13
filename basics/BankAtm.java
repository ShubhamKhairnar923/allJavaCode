package basics;
import java.util.*;

public class BankAtm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String custname , ifsc , bankname , ch;
		int atmpin , choice;
		long accno , balance ,  withdraw , deposite;
		
		Scanner s = new Scanner(System.in);
		
		
		
		balance = 100000;
		
		System.out.println("custname , accno , bankname  , atmpin , and ifsc");
		custname = s.next();
		accno = s.nextLong();
		bankname = s.next();
		atmpin = s.nextInt();
		ifsc = s.next();
		System.out.println("Bank name: "+ bankname);
		System.out.println("Custmore name: "+custname);
		System.out.println("Account number: "+accno);
		System.out.println("IFSC: "+ifsc);
		
		do
		{
		
		System.out.println("1. for check balance");
		System.out.println("2. for check withdraw");
		System.out.println("3. for check deposite");
		System.out.println("4. for check chance atm pin");
		
		System.out.println("Enter your choice : ");
		choice = s.nextInt();
		
		if(accno==1234567890 && ifsc.equalsIgnoreCase("ABC123") && atmpin ==1234)
		{
		  System.out.println("Welcome "+custname+ "In State bank of india");
		  switch(choice) {
		  case 1:
			  System.out.println("Balance is "+balance);
			  break;
			  
		  case 2:
			  System.out.println("Enter withdraw amount : ");
			  withdraw = s.nextLong();
			   
			  if(balance>withdraw) {
				  
				  balance = balance - withdraw;
				  System.out.println("Amount withdraw is: "+withdraw);
				  System.out.println("Balance is: "+balance);
			  }
			  else {
				  System.out.println("Insufficient Funds");
			  }
			  break;
			  
		  case 3:
			  System.out.println("Enter amount to deposite: ");
			  deposite = s.nextLong();
			  
			  balance = balance + deposite;
			  System.out.println("Amount deposite is: "+deposite);
			  System.out.println("Balance is: "+balance);
			  break;
			  
		  case 4:
			  System.out.println("Enter new Atm pin: ");
			  atmpin = s.nextInt();
			  
			  System.out.println("Atm pin Change Successfully");
			  break;
			  
			  default:
				  System.out.println("Enter choice Between 1 to 4 only.");
				  break;
		  }
		}
		else 
		{
			System.out.println("Invalid information");
		}
		
		System.out.println("Do you want to continues : yes or no ");
		
		ch = s.next();
		}while(ch.equalsIgnoreCase("yes"));

		

	}

}
