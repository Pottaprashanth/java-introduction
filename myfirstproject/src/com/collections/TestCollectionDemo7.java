package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestCollectionDemo7 {

	public static void main(String[] args) {
		List<Integer> numbers=new ArrayList<Integer>();
		numbers.add(0,10); //0
//		numbers.add(1,20);
		numbers.add(1);  // 2
		numbers.add(2);   //3
		numbers.add(1,10);//1
		numbers.add(3);   //6
		numbers.add(4,100); //5
	
//		numbers.add(6,200);
		
		
		System.out.println(numbers);
		System.out.println(numbers.get(5));
		
		for(int i=0;i<numbers.size();i++) {
			System.out.println(numbers.get(i));
		}
		System.out.println("________________________");
		for(int n:numbers) {
			System.out.println(n);
		}
		System.out.println("________________________");
		Iterator<Integer> itr=numbers.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
