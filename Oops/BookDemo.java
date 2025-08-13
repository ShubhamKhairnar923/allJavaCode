package Oops;

class Books{
	
	int price;
	long isbnno;
	String title , autharname;
}

public class BookDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Books b1 = new Books();
		b1.price = 1500;
		b1.isbnno = 12345678;
		b1.title = "The Hitchhiker's Guide to the Galaxy";
		b1.autharname = "Douglas Adams";
		
		Books b2 = new Books();
		b2.price = 1200;
		b2.isbnno = 894561235555l;
		b2.title = "Was Told There'd Be Cake: Essays.";
		b2.autharname = "Sloane Crosley";
		
        Books b[] = new Books[2];
		
		b[0]=b1;
		b[1]=b2;
		
       System.out.println("Books details are as follow : ");
		
		for(int i = 0;i<b.length;i++)
		{
			System.out.println(b[i].price+" "+b[i].isbnno+" "+b[i].title+" "+b[i].autharname);
		}
		

	}

}
