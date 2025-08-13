package Multithreading1;

public class World implements Runnable {
	
//	extend Thread

	@Override
	public void run() {
		// TODO Auto-generated method stub
//		super.run();
		
		for(;;) {
			System.out.println("world");
		}
	}

	 

}
