package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MissingNumbers {
	public static void main(String[] args) {
		List<Integer> n = new ArrayList<Integer>();
		n.add(1);
		n.add(3);
		n.add(4);
		n.add(5);
		n.add(7);
		n.add(10);
		int max = Collections.max(n);
		for (int i = 1; i <=max; i++) {
			if (!n.contains(i)) {
				System.out.println(i);
			}

		}
	}

}
