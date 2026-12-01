package CollectionsFrameworks;

import java.util.ArrayDeque;
import java.util.Iterator;

public class SimpleArrayDequeue {

	public static void main(String[] args) {
     ArrayDeque	ad	=new ArrayDeque();
     ad.add(100);
 	ad.add(3.7f);
 	ad.add(200);
 	ad.add(3.7f);
 	ad.add("muskan");
 	
 	System.out.println(ad);
 	System.out.println(ad.peek());
 	System.out.println(ad.peekFirst());
 	System.out.println(ad.peekLast());
 	System.out.println(ad.poll());
 	System.out.println(ad);
 	System.out.println(ad.pollFirst());
 	System.out.println(ad.pollLast());
 	Iterator itr=ad.iterator();
 	while(itr.hasNext()) {
 		System.out.println(itr.next());
 	}
 	Iterator ditr=ad.descendingIterator();
 	while(ditr.hasNext()) {
 		System.out.println(ditr.next());
 	}
		
	}

}
