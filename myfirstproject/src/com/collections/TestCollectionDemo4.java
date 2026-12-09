package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo4 {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<String>();

		boys.add("Prashanth");
		boys.add("Surya");
		boys.add("Shivadeep");
		boys.add("Tanzeel");
		boys.add("Teja");
		boys.add("Teja");
		boys.add("Teja");
		boys.add("Vamshi");
//		for (String b : boys) {
//			System.out.println(b);
//		}

		Iterator<String> itr = boys.iterator();
//		itr.next();
//		itr.remove();
//		System.out.println(boys);
		itr.next();
		itr.hashCode();
		itr.forEachRemaining(System.out::println);
//
//
//		System.out.println("Accessed element: " + itr.next());
//
//		System.out.println("Remaining elements:");
//
//		itr.forEachRemaining(System.out::println);
	}

}
