package collectionFrameworkPractice;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class EnummapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //aaray of size same as enum
		//{_,"GYM',_,_};
		//no hashing
		//ordinal/index is used
		//faster than hashmap
		//memory efficient
		Map<Day, String> map = new EnumMap<>(Day.class);
		map.put(Day.TUESDAY, "Gym");
		map.put(Day.MONDAY, "Walk");
		System.out.println(Day.TUESDAY.ordinal());
		System.out.println(Day.TUESDAY);
		System.out.println(map);
	}
	

}

enum Day{
	MONDAY , TUESDAY , WEDNESDAY , THURSDAY , FRIDAY , SATURDAY , SUNDAY 
}
