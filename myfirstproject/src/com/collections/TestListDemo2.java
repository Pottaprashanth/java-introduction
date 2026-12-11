package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class TestListDemo2 {

	public static void main(String[] args) {
		List<String> names = new ArrayList<String>();
		names.add("Rohit");
		names.add("Rahul");
		names.add("Hardik");
		names.add("Gill");
		names.add("Abhishek");
		names.add(1, "Prashanth");
		System.out.println(names);
		names.remove("Hardik");
		System.out.println(names);

		System.out.println("_________________________________________");
        Iterator<String> itr=names.iterator();
        while(itr.hasNext()) {
        	System.out.println(itr.next());
        }
        
    	System.out.println("_________________________________________");
		ListIterator<String> it = names.listIterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
    	System.out.println("_________________________________________");
		while (it.hasPrevious()) {
			System.out.println(it.previous());

		}
	}

}
