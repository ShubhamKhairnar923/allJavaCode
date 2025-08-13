package collectionFrameworkPractice;

import java.util.List;

public class CopyOnWriteArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> shopingList = new java.util.concurrent.CopyOnWriteArrayList<String>();
		
		shopingList.add("Milk");
		shopingList.add("Eggs");
		shopingList.add("Bread");
		System.out.println("Intial shopping list :"+shopingList);
		
		for(String item : shopingList) {
			System.out.println(item);
			if(item.equals("Eggs")) {
				shopingList.add("Butter");
			}
		}
		//purani = new
		System.out.println("Updated shpping list : "+shopingList);

	}

}
