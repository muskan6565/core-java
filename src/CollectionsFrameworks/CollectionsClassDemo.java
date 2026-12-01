package CollectionsFrameworks;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsClassDemo {

	public static void main(String[] args) {
		ArrayList<Integer>	al = new ArrayList<Integer>();
		al.add(1400);
		al.add(200);
		al.add(4300);
		al.add(400);
		al.add(400);
		al.add(500);
		al.add(890);
		Collections.sort(al);
		Collections.max(al);
		Collections.min(al);
		Collections.replaceAll(al,200,2000);
		Collections.sort(al);
		System.out.println(al);
		Collections.shuffle(al);
		System.out.println(al);
		
	}

}
