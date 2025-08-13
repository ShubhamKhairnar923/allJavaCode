package myTread;

//creating our thread using runnable interface
public class MyThread implements Runnable {
	
	public void run() {
		
		//tawk for thread...
		for(int i=1;i<=10;i++)
		{
			System.out.println("Value of i is "+i);
			
			try {
				Thread.sleep(1000);
			}catch(Exception e){
				
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyThread t1 = new MyThread();
		
		Thread thr = new Thread(t1);
		
		//object of MyThread1
		
		MyThread1 t2 = new MyThread1();
		
		thr.start();
		t2.start();

	}

}
