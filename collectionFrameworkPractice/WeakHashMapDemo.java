package collectionFrameworkPractice;

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WeakHashMap<String, Image> weakHashMap = new WeakHashMap<>();
//		String key1 = new String("img1");
//		String key2 = new String("img2");
//		weakHashMap.put(key1, new Image("Image 1"));
//		weakHashMap.put(key2, new Image("Image 2"));
		
		loadCache(weakHashMap);
		System.out.println(weakHashMap); 
		System.gc();
		
		simulateApplicationRunning();
		System.out.println("Catch after running (some entry may be cleard)"+ weakHashMap);

	 	
	}
	
	public static void loadCache(Map<String,Image> weakHashMap ) {
		
		String key1 = new String("img1");
		String key2 = new String("img2");
		weakHashMap.put(key1, new Image("Image 1"));
		weakHashMap.put(key2, new Image("Image 2")); 
	}
	
	private static void simulateApplicationRunning() {
		
		try {
			System.out.println("Simulating application running");
			Thread.sleep(5000);
		}catch (Exception e) {
			// TODO: handle exception
		}
	}

}

class Image{
	
	private String name;

	public Image(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return name;
	}
	
	
	
	
}
