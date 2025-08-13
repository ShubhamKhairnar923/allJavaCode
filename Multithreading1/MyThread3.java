package Multithreading1;

public class MyThread3 extends Thread {
	
	public MyThread3(String name) {
		super(name);
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0;i<5;i++) {
			System.out.println(Thread.currentThread().getName()+" is running");
			Thread.yield();
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyThread3 t1 = new MyThread3("t1");
		MyThread3 t2 = new MyThread3("t2");
		t1.start();
		t2.start();

	}


}
