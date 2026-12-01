package CollectionsFrameworks;

import java.util.ArrayDeque;

public class ArrayDequeImp {

	public static void main(String[] args) {
		 ArrayDeque<Integer> aq= new ArrayDeque<Integer>();
		 aq.add(10);
			aq.add(30);
			//aq.add(10.2f);
			//aq.add(null);
			//aq.add("mussu");
			System.out.println(aq);
			aq.addFirst(65);
			System.out.println(aq);


	}

}
