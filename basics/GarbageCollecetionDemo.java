package basics;

class GarbajeCollection{
	
	static int count;
	
	GarbajeCollection()
	{
		count++;
		System.out.println("object created : "+count);
	}
	
	protected void finalize() {
		System.out.println("object destroyed : "+count);
		count--;
	}
	}

public class GarbageCollecetionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GarbajeCollection obj1 = new GarbajeCollection();
		GarbajeCollection obj2 = new GarbajeCollection();
		GarbajeCollection obj3 = new GarbajeCollection();
		GarbajeCollection obj4 = new GarbajeCollection();
		
		obj1=null;
		obj2=null;
		obj3=null;
		obj4=null;
		
		System.gc();
		
		

	}

}
