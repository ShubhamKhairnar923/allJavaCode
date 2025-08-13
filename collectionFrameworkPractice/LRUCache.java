package collectionFrameworkPractice;

import java.util.LinkedHashMap;

public class LRUCache<K,V> extends LinkedHashMap<K, V> {
	
	private int capacity;
	
	public LRUCache(int capacity) {
		super(capacity , 0.75f , true);
		this.capacity = capacity;
	}
	
	@Override
	protected boolean removeEldestEntry(java.util.Map.Entry<K, V> eldest) {
		// TODO Auto-generated method stub
		
		return size() > capacity;
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LRUCache<String, Integer> lruCache = new LRUCache<String, Integer>(3);
		lruCache.put("Bob", 99);
		lruCache.put("Alice", 89);
		lruCache.put("Ram", 91);
		lruCache.put("Rahul", 89);
		
		lruCache.get("Bob");
		System.out.println(lruCache);

	}

	

}
