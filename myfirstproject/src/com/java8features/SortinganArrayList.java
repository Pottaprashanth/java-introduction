package com.java8features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortinganArrayList {

	public static void main(String[] args) {
		List<Integer> l = new ArrayList<Integer>(Arrays.asList(50, 20, 40, 10, 30));
		System.out.println(l);
		Comparator<Integer> c = (a, b) -> Integer.compare(a, b);
		l.sort(c);
		System.out.println(l);
		Comparator<Integer> d = (a, b) -> Integer.compare(b, a);
		l.sort(d);
		System.out.println(l);

	}

}
