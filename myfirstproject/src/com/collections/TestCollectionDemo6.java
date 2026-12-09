package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo6 {

	public static void main(String[] args) {
		Collection<String> fruits = new ArrayList<String>();
		fruits.add("Mango");
		fruits.add("Orange");
		fruits.add("Banana");
		fruits.add("Apple");
		System.out.println(fruits.size());
		Object[] fa = fruits.toArray();
		for (Object obj : fa) {
			System.out.println(obj);
		}
		Collection<String> veg = new ArrayList<String>();
		veg.add("Tamato");
		veg.add("Potato");
		veg.add("Carrot");
		veg.add("Onion");
		veg.add("Banana");
		
		String[] va = veg.toArray(new String[0]);
		for (String obj : va) {
			System.out.println(obj);
		}
		System.out.println(veg);
		System.out.println(fruits.retainAll(veg));
		System.out.println(fruits);
		System.out.println(veg);
	}

}
