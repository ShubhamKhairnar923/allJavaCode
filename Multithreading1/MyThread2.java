package Multithreading1;

public class MyThread2 extends Thread {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
		try {
			Thread.sleep(1000);
			System.out.println("Thread is running...");
		}catch(Exception e) {
			System.out.println("Thread interruption: "+e);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyThread2 t1 = new MyThread2();
		t1.start(); 
		t1.interrupt();

	}

}
