package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo3 {

	public static void main(String[] args) {
		Collection<Character> c3 = new ArrayList<>();
		c3.add('a');
		c3.add('A');
		System.out.println(c3.hashCode());
		Collection<Character> c4 = new ArrayList<>();
		c4.add('A');
		c4.add('a');
		
		System.out.println(c3.hashCode());
		System.out.println(c3.equals(c4));

		Collection<Integer> c1 = new ArrayList<Integer>();
		c1.add(10);//31*1+10=41
		c1.add(20);//31*41+20=1291
		c1.add(30);//31*1291+30=40051
		System.out.println(c1.hashCode());
		System.out.println(c1);
		Collection<Integer> c2 = new ArrayList<Integer>();
		c2.add(10);//31*1+10=41
		c2.add(30);//31*41+30=1,301
		c2.add(20);//31*1301+20=40351
		//40051 , 40351 false
		System.out.println(c2.hashCode());
		System.out.println(c2);
		System.out.println(c1.equals(c2));
		
		Collection<String> c5 = new ArrayList<>();
		c5.add("Spring boot");
		if(c5.isEmpty()) {
			c5.add("java");
		}
		System.out.println(c5);

	}

}
