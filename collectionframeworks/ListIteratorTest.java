package collectionframeworks;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> al = new ArrayList<String>();
		al.add("Hello");
		al.add("Hi");
		al.add("Welcome");
		
		ListIterator lt = al.listIterator();
		
		while(lt.hasNext()) {
			System.out.print(lt.next()+" ");
		}
		System.out.println();
		
		while(lt.hasPrevious()) {
			System.out.print(lt.previous()+" ");
		}
	}

}
