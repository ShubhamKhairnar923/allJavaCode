package myTread;

public class Consumer extends Thread {
	
	Company c;
	
	Consumer(Company c){
		this.c = c;
	}
	
	public void run()
	{
		while(true) {
			this.c.consume_item();
			try {
				Thread.sleep(2000);
			}catch(Exception e) {
				
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
