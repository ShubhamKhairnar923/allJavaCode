package Multithreading1;

public class MyThread1 extends Thread{
	
	public MyThread1(String name) {
		super(name);
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
//		super.run();
//		System.out.println("Thread is running...");
		
//			try {
//				Thread.sleep(5000);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
		
		for(int i=0;i<5;i++) {
			String a = "";
			for(int j=0;j<10000;j++) {
				a += "a";
			}
			System.out.println(Thread.currentThread().getName()+" - Priority: "+ Thread.currentThread().getPriority()+ "- count: "+i);
			try {
				Thread.sleep(10);
			}catch (Exception e) {
				// TODO: handle exception
			}
		}
		
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		MyThread1 t1 = new MyThread1();
//		t1.start();
//		t1.join();
//		System.out.println("Hello");
		
		
MyThread1 l = new MyThread1("low priority thread");
MyThread1 m = new MyThread1("medium priority thread");
MyThread1 h = new MyThread1("high priority thread");
l.setPriority(Thread.MIN_PRIORITY);
m.setPriority(Thread.NORM_PRIORITY);
h.setPriority(Thread.MAX_PRIORITY);
l.start();
m.start();
h.start();
		

	}

}
