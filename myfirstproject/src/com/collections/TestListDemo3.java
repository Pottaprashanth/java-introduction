package com.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestListDemo3 {

	public static void main(String[] args) {
		List<String> names = new ArrayList<String>();
		names.add("Rohit"); // 0
		names.add("Rahul");// 2
		names.add("Hardik");// 3
		names.add("Gill");// 4
		names.add("Abhishek");// 5
		names.add(1, "Prashanth");// 1
		System.out.println(names);
		List<String> subnames = names.subList(2, 5);
		subnames.add("Pavan");
		System.out.println(subnames);
		System.out.println(names);
		names.sort(Comparator.reverseOrder());
		System.out.println(names);
		names.sort(Comparator.naturalOrder());
		System.out.println(names);

	}
}
