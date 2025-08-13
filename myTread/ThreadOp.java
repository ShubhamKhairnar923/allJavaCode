package myTread;

class UserThread extends Thread{
	
	public void run() {
		//task for thread
		System.out.println("this is user defined thread.");
	}
}

public class ThreadOp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Program started...");
		int x = 25+56;
		System.out.println("Sum is "+x);
		//Thread...
		Thread t = Thread.currentThread();
		String tname = t.getName();
		System.out.println("current running thread "+tname);
		
		//setName
		
		t.setName("MyMain");
		System.out.println(t.getName());
		
		try {
			Thread.sleep(5000);
		}catch(Exception e) {
			
		}
		
		System.out.println(t.getId());
		
		//going to start user defined thread.
		
		System.out.println("Program ended...");
		
		UserThread thread = new UserThread();
		thread.start();
		
		
	}

}
