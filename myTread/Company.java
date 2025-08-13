package myTread;

public class Company {
	
	int n;
	boolean f = false;
	//f false a : chance producer
	//f ture : chance consumer
	
   synchronized	public void produce_item(int n) throws Exception {
	   
	   if(f) {
		   wait();
	   }
	   
		this.n = n;
		System.out.println("Produce : "+this.n);
		f=true;
		notify();
	}
	
   synchronized	public int consume_item () throws Exception
	{
	   if(!f) {
		   wait();
	   }
		System.out.println("Consumed : "+this.n);
		return this.n;
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
