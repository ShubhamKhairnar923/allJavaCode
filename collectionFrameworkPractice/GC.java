package collectionFrameworkPractice;

import java.lang.ref.WeakReference;

public class GC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Phone phone = new Phone("Apple" , "16 pro max");
//        System.out.println(phone);
		
		WeakReference<Phone> weakReference = new WeakReference<Phone>(new Phone("Apple" , "16 pro max"));
		
		System.out.println(weakReference.get());
		System.gc();
		
		try {
			Thread.sleep(10000);
		}catch (Exception e) {
			
		}
		
		System.out.println(weakReference.get());
        
		
	}
}
	
	class Phone{
		
		String brand;
		String model;
		
		public Phone(String brand, String model) {
			this.brand = brand;
			this.model = model;
		}

		@Override
		public String toString() {
			return "Phone [brand=" + brand + ", model=" + model + "]";
		}
		
		
		
		
	

}
