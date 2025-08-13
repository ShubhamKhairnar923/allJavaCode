package collectionFrameworkPractice;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class idenTityHashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String key1 = new String("key");
		String key2 = new String("key");
		System.out.println(System.identityHashCode(key1));
		System.out.println(System.identityHashCode(key2));
		System.out.println(key1.hashCode());
		System.out.println(key2.hashCode());
		Map<String, Integer> map = new IdentityHashMap<>();
		//IdentityHashCode and ==(adrress will be check) user
		//equal method does not use
		// object hascode can be use
		//dose not use class hash code 
		map.put(key1, 1);
		map.put(key2, 2);
		System.out.println(key1.equals(key2));
		System.out.println(map);
	}

}
