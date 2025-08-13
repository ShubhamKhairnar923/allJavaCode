package myTread;

public class MyThread1 extends Thread {
	
	public void run()
	{
		for(int i = 10;i>=1;i--)
		{
			System.out.println("thrad i is ="+i);
			try {
				Thread.sleep(2000);
			}catch(Exception e)
			{
				
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		

	}

}
