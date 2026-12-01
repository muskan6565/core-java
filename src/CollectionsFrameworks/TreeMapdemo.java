package CollectionsFrameworks;

import java.util.TreeMap;

public class TreeMapdemo {

	public static void main(String[] args) {
		TreeMap<Integer,Integer> tm=new TreeMap<Integer,Integer>();
		tm.put(0, 10);//no duplicates for keys
		tm.put(0, 10);
		tm.put(2, 10);//values can be duplicated
		tm.put(3, 50);
		tm.put(5, 70);
		tm.put(6, 7);
		tm.pollFirstEntry();
		System.out.println(tm);

	}

}
