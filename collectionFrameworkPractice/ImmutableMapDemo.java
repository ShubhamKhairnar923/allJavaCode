package collectionFrameworkPractice;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Map<String, Integer> map1 = new HashMap<String, Integer>();
		map1.put("A", 1);
		map1.put("B", 2);
	    Map<String, Integer> map2 =	Collections.unmodifiableMap(map1);
	    System.out.println(map2);
//	    map.put("C",3); throw exception
	    
	    //but m1 can be modify so its drawback
	    
	    //so we can use 
	    
	    //can not be modify or chang=g 
	    //only use 10 key value paires
	   Map<String, Integer> map3 = Map.of("Map",98,"Vivek",89);
//	    map.put
	   
	   //can not be modify or chang=g 
	    //number of key value paires
	   Map<String, Integer> map4 =  Map.ofEntries(Map.entry("Map",98),Map.entry("Vivek",89));
	    
	}

}
