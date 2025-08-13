package collectionFrameworkPractice;

import java.util.Hashtable;

public class HashTableDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Hashtable<Integer, String> hashtable = new Hashtable<>();
		//hashtable is synchornize
		//no null key or value
		//legecy class 
		//replce to the concureentHashMap
		//slower than hashmap
		//only linkedList in case of collision
		//all methods are synchronize
		hashtable.put(1, "Apple");
		hashtable.put(2, "Banana");
		hashtable.put(3,  "Cherry");
		System.out.println(hashtable);
		System.out.println(hashtable.get(2));
	}

}
