package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo5 {
	public static void main(String[] args) {
		Collection<Integer> c1 = new ArrayList<Integer>();
		c1.add(10);
		c1.add(30);
		c1.add(20);
		c1.add(40);
		System.out.println(c1);
		Collection<Integer> c2 = new ArrayList<Integer>();
		c2.add(50);
		c2.add(60);
		c2.add(70);
		c2.add(80);
		System.out.println(c2);
		Collection<Integer> c3 = new ArrayList<Integer>();
	    c3.addAll(c1);	
	    c3.addAll(c2);
	    c3.clear();
//	  System.out.println(c3.removeAll(c1));
	    System.out.println(c3);
	    System.out.println("___________________________");
	
		Collection<Integer> c = new ArrayList<Integer>();
		c.add(10);
		c.add(30);
		c.add(20);
		c.add(40);
		c.add(50);
		c.add(60);
		Iterator<Integer> itr = c.iterator();
		while (itr.hasNext()) {
			Integer i = itr.next();
			if (i == 30) {
				itr.remove();
			}
		}
		System.out.println(c.remove(20));
		System.out.println(c.removeAll(c));
		System.out.println(c);

	}

}
