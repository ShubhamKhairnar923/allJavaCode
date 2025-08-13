package collectionFrameworkPractice;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Integer, String> map = new HashMap<>();
		map.put(11, "Akshit");
		map.put(21, "Sneha");
		map.put(3, "Shubham");
		System.out.println(map);
		
		
		String s = map.get(3);
		System.out.println(s);
		
		System.out.println(map.containsKey(21));
		System.out.println(map.containsValue("Shubham"));
		
		Set<Integer> keys = map.keySet();
		for(int i : keys) {
			System.out.println(map.get(i));
		}
		
		for(int i:map.keySet()) {
			System.out.println(map.get(i));
		}
		
	Set<Map.Entry<Integer, String>> entries = 	map.entrySet();
	
	for(Map.Entry<Integer, String> entry : entries) {
//		System.out.println(entry.getKey()+": "+entry.getValue());
		entry.setValue(entry.getValue().toUpperCase());
	}
	System.out.println(map);
	
//	map.remove(11);
	boolean remove =  map.remove(11,"Shreyassh");
	System.out.println(remove);
	
	}

	
	
	

}
