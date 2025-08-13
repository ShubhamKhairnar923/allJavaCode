package collectionFrameworkPractice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class LinkedHashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap(11,0.7f,true);
		HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
		
		linkedHashMap.put("Orange", 10);
		linkedHashMap.put("Apple", 20);
		linkedHashMap.put("Guava", 13);
		
		linkedHashMap.get("Apple");
		
		for(Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
			System.out.println(entry.getKey()+": "+entry.getValue());
		}
		
		
		HashMap<String, Integer> hashMap1 = new HashMap<String, Integer>();
		LinkedHashMap linkedHashMap1 = new LinkedHashMap(hashMap1);
		
		hashMap1.put("Shubham", 91);
		hashMap1.put("Bob", 80);
		hashMap1.put("Akshit", 78);
		
		Integer res = hashMap1.getOrDefault("Shubham", 0);
		hashMap1.putIfAbsent("Shubham", 92);
		hashMap1.put("Shubham", 92);
		System.out.println(res);
		System.out.println(hashMap1);
		
	}

}
