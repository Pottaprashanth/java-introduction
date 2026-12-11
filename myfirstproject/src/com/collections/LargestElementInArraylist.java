package com.collections;

import java.util.ArrayList;
import java.util.List;

public class LargestElementInArraylist {

	public static void main(String[] args) {
		List<Integer> l = new ArrayList<Integer>();
		l.add(20);
		l.add(30);
		l.add(200);
		l.add(40);
		l.add(100);
		l.add(350);
		l.add(500);

		int largest = l.get(0);

		for (int i = 1; i < l.size(); i++) {
			int current = l.get(i);

			if (current > largest) {
				largest = current;
			}
		}

		System.out.println(largest);
	}
}
