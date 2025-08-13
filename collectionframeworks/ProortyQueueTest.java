package collectionframeworks;
//asending order will be follow
import java.util.Iterator;
import java.util.PriorityQueue;

public class ProortyQueueTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		PriorityQueue<String> queue = new PriorityQueue<String>();
		queue.add("hii");
		queue.add("i");
		queue.add("love");
		queue.add("java");
		
		System.out.println("At the head of the queue : "+queue.element());
		System.out.println("At the head of the queue : "+queue.peek());
		System.out.println("Iterating the queue elements");
		Iterator itr = queue.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		queue.remove();
		queue.poll();
		System.out.println("After removing two elements: ");
		Iterator itr1 = queue.iterator();
		while(itr1.hasNext())
		{
			System.out.println(itr1.next());
		}
		
	}

}
