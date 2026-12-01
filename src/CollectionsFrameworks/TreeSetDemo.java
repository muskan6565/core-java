package CollectionsFrameworks;

import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {

		TreeSet<Integer> ts=new TreeSet<Integer>();//<> genarics	
		ts.add(10);
		ts.add(30);
		ts.add(10);
		//ts.add(null);//cannot store null
		ts.add(50);
		System.out.println(ts);


	}

}
